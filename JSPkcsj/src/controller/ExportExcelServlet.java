package controller;

import dao.StudentDAO;
import model.Student;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@WebServlet("/ExportExcelServlet")
public class ExportExcelServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        System.out.println("=== ExportExcelServlet 被调用 ===");

        try {
            // 获取筛选参数（与StudentListServlet相同的参数）
            String searchKeyword = request.getParameter("search");
            String classIdStr = request.getParameter("classId");

            System.out.println("搜索关键词: " + searchKeyword);
            System.out.println("班级ID: " + classIdStr);

            StudentDAO dao = new StudentDAO();
            List<Student> students;

            // 使用相同的筛选逻辑获取数据
            if (searchKeyword != null && !searchKeyword.trim().isEmpty()) {
                students = dao.searchStudents(searchKeyword);
            } else if (classIdStr != null && !classIdStr.isEmpty()) {
                int classId = Integer.parseInt(classIdStr);
                students = dao.getStudentsByClassId(classId);
            } else {
                students = dao.getAllStudents();
            }

            System.out.println("获取到筛选后学生数据数量: " + (students != null ? students.size() : "null"));

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            try (Workbook wb = new XSSFWorkbook()) {
                Sheet sheet = wb.createSheet("学生信息");

                // 设置默认列宽
                sheet.setDefaultColumnWidth(20);

                // 创建样式
                CellStyle headerStyle = createHeaderStyle(wb);
                CellStyle dataStyle = createDataStyle(wb);
                CellStyle titleStyle = createTitleStyle(wb);

                // 创建标题行（显示筛选条件）
                int rowNum = 0;
                Row titleRow = sheet.createRow(rowNum++);
                Cell titleCell = titleRow.createCell(0);
                titleCell.setCellValue(generateExportTitle(searchKeyword, classIdStr));
                titleCell.setCellStyle(titleStyle);
                sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 5));

                // 创建表头
                Row headerRow = sheet.createRow(rowNum++);
                String[] headers = {"学号", "姓名", "性别", "班级", "电话", "邮箱"};
                for (int i = 0; i < headers.length; i++) {
                    Cell cell = headerRow.createCell(i);
                    cell.setCellValue(headers[i]);
                    cell.setCellStyle(headerStyle);
                }

                // 填充数据
                for (Student student : students) {
                    Row row = sheet.createRow(rowNum++);
                    createCell(row, 0, student.getSno(), dataStyle);
                    createCell(row, 1, student.getName(), dataStyle);
                    createCell(row, 2, student.getGender(), dataStyle);
                    createCell(row, 3, student.getClassName(), dataStyle);
                    createCell(row, 4, student.getPhone(), dataStyle);
                    createCell(row, 5, student.getEmail(), dataStyle);
                }

                // 智能自动调整列宽
                for (int i = 0; i < headers.length; i++) {
                    sheet.autoSizeColumn(i);
                    int currentWidth = sheet.getColumnWidth(i);

                    // 设置合理的列宽范围
                    if (currentWidth < 8000) {
                        sheet.setColumnWidth(i, 8000);
                    } else if (currentWidth > 16000) {
                        sheet.setColumnWidth(i, 16000);
                    } else {
                        sheet.setColumnWidth(i, currentWidth + 1000);
                    }
                }

                // 设置筛选器（自动筛选）
                sheet.setAutoFilter(new CellRangeAddress(1, 1, 0, headers.length - 1));

                // 冻结前两行（标题和表头）
                sheet.createFreezePane(0, 2, 0, 2);

                wb.write(baos);
            }

            // 设置响应头
            byte[] excelBytes = baos.toByteArray();

            response.reset();
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

            // 生成带时间戳的文件名
            String fileName = generateFileName(searchKeyword, classIdStr);
            String encodedFileName = new String(fileName.getBytes("UTF-8"), "ISO-8859-1");
            response.setHeader("Content-Disposition", "attachment; filename=" + encodedFileName);

            response.setContentLength(excelBytes.length);

            // 写入响应
            ServletOutputStream out = response.getOutputStream();
            out.write(excelBytes);
            out.flush();
            out.close();

            System.out.println("=== 筛选版Excel文件下载完成，文件大小: " + excelBytes.length + " bytes ===");

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("=== 导出失败: " + e.getMessage() + " ===");

            if (!response.isCommitted()) {
                response.reset();
                response.setContentType("text/html;charset=UTF-8");
                response.getWriter().println("导出失败: " + e.getMessage());
            }
        }
    }

    /**
     * 生成导出标题（显示筛选条件）
     */
    private String generateExportTitle(String searchKeyword, String classIdStr) {
        StringBuilder title = new StringBuilder("学生信息表");

        if (searchKeyword != null && !searchKeyword.trim().isEmpty()) {
            title.append(" - 搜索关键词: ").append(searchKeyword);
        }

        if (classIdStr != null && !classIdStr.isEmpty()) {
            title.append(" - 班级ID: ").append(classIdStr);
        }

        title.append(" - 导出时间: ").append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));

        return title.toString();
    }

    /**
     * 生成文件名
     */
    private String generateFileName(String searchKeyword, String classIdStr) {
        StringBuilder fileName = new StringBuilder("学生信息");

        if (searchKeyword != null && !searchKeyword.trim().isEmpty()) {
            fileName.append("_搜索_").append(searchKeyword);
        }

        if (classIdStr != null && !classIdStr.isEmpty()) {
            fileName.append("_班级_").append(classIdStr);
        }

        fileName.append("_").append(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))
                .append(".xlsx");

        return fileName.toString();
    }

    /**
     * 创建标题样式
     */
    private CellStyle createTitleStyle(Workbook wb) {
        CellStyle style = wb.createCellStyle();

        // 设置字体：加粗、蓝色
        Font font = wb.createFont();
        font.setBold(true);
        font.setColor(IndexedColors.DARK_BLUE.getIndex());
        font.setFontHeightInPoints((short) 12);
        style.setFont(font);

        // 居中对齐
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);

        return style;
    }

    /**
     * 创建表头样式
     */
    private CellStyle createHeaderStyle(Workbook wb) {
        CellStyle style = wb.createCellStyle();

        // 设置字体：加粗、白色
        Font font = wb.createFont();
        font.setBold(true);
        font.setColor(IndexedColors.WHITE.getIndex());
        font.setFontHeightInPoints((short) 11);
        style.setFont(font);

        // 设置背景色：蓝色
        style.setFillForegroundColor(IndexedColors.ROYAL_BLUE.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        // 设置边框
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        style.setTopBorderColor(IndexedColors.BLACK.getIndex());
        style.setBottomBorderColor(IndexedColors.BLACK.getIndex());
        style.setLeftBorderColor(IndexedColors.BLACK.getIndex());
        style.setRightBorderColor(IndexedColors.BLACK.getIndex());

        // 居中对齐
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);

        return style;
    }

    /**
     * 创建数据行样式
     */
    private CellStyle createDataStyle(Workbook wb) {
        CellStyle style = wb.createCellStyle();

        // 设置字体
        Font font = wb.createFont();
        font.setFontHeightInPoints((short) 10);
        style.setFont(font);

        // 设置边框
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        style.setTopBorderColor(IndexedColors.GREY_50_PERCENT.getIndex());
        style.setBottomBorderColor(IndexedColors.GREY_50_PERCENT.getIndex());
        style.setLeftBorderColor(IndexedColors.GREY_50_PERCENT.getIndex());
        style.setRightBorderColor(IndexedColors.GREY_50_PERCENT.getIndex());

        // 垂直居中
        style.setVerticalAlignment(VerticalAlignment.CENTER);

        return style;
    }

    /**
     * 创建单元格的辅助方法
     */
    private void createCell(Row row, int column, String value, CellStyle style) {
        Cell cell = row.createCell(column);
        cell.setCellValue(value != null ? value : "");
        cell.setCellStyle(style);
    }
}