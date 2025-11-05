    package com.octl2.api.service.impl;

    import com.octl2.api.consts.Const;
    import com.octl2.api.dto.LogisticProjection;
    import com.octl2.api.repository.DefaultDeliveryRepositor;
    import com.octl2.api.service.ExportData;
    import lombok.RequiredArgsConstructor;
    import lombok.extern.slf4j.Slf4j;
    import org.apache.poi.ss.usermodel.Cell;
    import org.apache.poi.ss.usermodel.Row;
    import org.apache.poi.ss.usermodel.Sheet;
    import org.apache.poi.ss.usermodel.Workbook;
    import org.apache.poi.xssf.usermodel.XSSFWorkbook;
    import org.springframework.beans.factory.annotation.Value;
    import org.springframework.stereotype.Service;

    import java.io.ByteArrayInputStream;
    import java.io.ByteArrayOutputStream;
    import java.util.List;
    @Slf4j
    @Service
    @RequiredArgsConstructor
    public class ExportDataImpl implements ExportData {

        private final DefaultDeliveryRepositor defaultDeliveryRepositor;

        @Value("${logistics.levelMapping}")
        private Integer levelMapping;

        @Override
        public ByteArrayInputStream exportToExcel() {
            List<LogisticProjection> logisticList;
            String[] headers;
            String sheetName;

            // chọn dữ liệu theo level
            switch (levelMapping) {
                case Const.LEVEL_PROVINCE:
                    logisticList = defaultDeliveryRepositor.findLogisticsProvinceByLevel(levelMapping);
                    headers = Const.HEADER_LEVEL_1;
                    sheetName = "Province Logistics";
                    break;

                case Const.LEVEL_DISTRICT:
                    logisticList = defaultDeliveryRepositor.findLogisticsProvinceByLevel(levelMapping);
                    headers = Const.HEADER_LEVEL_2;
                    sheetName = "District Logistics";
                    break;

                case Const.LEVEL_SUB_DISTRICT:
                    logisticList = defaultDeliveryRepositor.findLogisticsProvinceByLevel(levelMapping);
                    headers = Const.HEADER_LEVEL_3;
                    sheetName = "SubDistrict Logistics";
                    break;

                default:
                    throw new IllegalArgumentException("Invalid level mapping: " + levelMapping);
            }

            try (Workbook workbook = new XSSFWorkbook();
                 ByteArrayOutputStream out = new ByteArrayOutputStream()) {

                Sheet sheet = workbook.createSheet(sheetName);

                // tạo header
                Row headerRow = sheet.createRow(0);
                for (int i = 0; i < headers.length; i++) {
                    Cell cell = headerRow.createCell(i);
                    cell.setCellValue(headers[i]);
                }

                // ghi dữ liệu
                int rowIdx = 1;
                for (LogisticProjection data : logisticList) {
                    Row row = sheet.createRow(rowIdx++);
                    int indexCell = 0;

                    setCell(row, indexCell++, data.getProvinceId());
                    setCell(row, indexCell++, data.getProvinceName());
                    if (levelMapping >= Const.LEVEL_DISTRICT) {
                        setCell(row, indexCell++, data.getLocationId());
                        setCell(row, indexCell++, data.getLocationName());

                    }

                    if (levelMapping == Const.LEVEL_SUB_DISTRICT) {
                        setCell(row, indexCell++, data.getLocationId());
                        setCell(row, indexCell++, data.getLocationName());
                    }

                    setCell(row, indexCell++, data.getFfmId());
                    setCell(row, indexCell++, data.getFfmName());
                    setCell(row, indexCell++, data.getLmId());
                    setCell(row, indexCell++, data.getLmName());
                    setCell(row, indexCell++, data.getWhId());
                    setCell(row, indexCell++, data.getWhName());
                }

                workbook.write(out);
                return new ByteArrayInputStream(out.toByteArray());

            } catch (Exception e) {
                throw new RuntimeException("Export Excel error", e);
            }
        }

        private void setCell(Row row, int index, Object value) {
            if (value == null) {
                row.createCell(index).setCellValue("");
            } else if (value instanceof Number) {
                row.createCell(index).setCellValue(((Number) value).doubleValue());
            } else {
                row.createCell(index).setCellValue(value.toString());
            }
        }
    }


    //package com.octl2.api.service.impl;
    //
    //import com.octl2.api.consts.Const;
    //import com.octl2.api.dto.LogisticProjection;
    //import com.octl2.api.repository.DefaultDeliveryRepositor;
    //import com.octl2.api.service.ExportData;
    //import lombok.RequiredArgsConstructor;
    //import org.apache.poi.ss.usermodel.Cell;
    //import org.apache.poi.ss.usermodel.Row;
    //import org.apache.poi.ss.usermodel.Sheet;
    //import org.apache.poi.ss.usermodel.Workbook;
    //import org.apache.poi.xssf.usermodel.XSSFWorkbook;
    //import org.springframework.beans.factory.annotation.Value;
    //import org.springframework.stereotype.Service;
    //
    //import java.io.ByteArrayInputStream;
    //import java.io.ByteArrayOutputStream;
    //import java.util.List;
    //
    //@Service
    //@RequiredArgsConstructor
    //public class ExportDataImpl implements ExportData {
    //
    //    private final DefaultDeliveryRepositor defaultDeliveryRepositor;
    //
    //    @Value("${logistics.levelMapping}")
    //    private Integer levelMapping;
    //
    //    @Override
    //    public ByteArrayInputStream exportToExcel() {
    //        List<LogisticProjection> logisticList;
    //        String[] headers;
    //        String sheetName;
    ////
    ////        switch (levelMapping) {
    ////            case Const.LEVEL_PROVINCE:
    //        logisticList = defaultDeliveryRepositor.findLogisticsProvinceByLevel(levelMapping);
    //        headers = Const.HEADER_LEVEL_1;
    //        sheetName = "Province Logistics";
    ////                break;
    ////            case Const.LEVEL_DISTRICT:
    ////                logisticList = defaultDeliveryRepositor.findLogisticsByProvinceAndLevel(
    ////                        Const.LEVEL_PROVINCE, Const.LEVEL_DISTRICT
    ////                );
    ////                headers = Const.HEADER_LEVEL_2;
    ////                sheetName = "District Logistics"
    ////                break;
    //////            case Const.LEVEL_SUB_DISTRICT:
    //////                logisticList = defaultDeliveryRepositor.dataSubDistrictLogisticExport();
    //////                headers = Const.HEADER_LEVEL_3;
    //////                sheetName = "Sub-District Logistics";
    //////                break;
    ////            default:
    ////                throw new IllegalArgumentException("Invalid level mapping: " + levelMapping);
    ////        }
    //
    //        try (Workbook workbook = new XSSFWorkbook();
    //             ByteArrayOutputStream out = new ByteArrayOutputStream()) {
    //
    //            Sheet sheet = workbook.createSheet(sheetName);
    //
    //            // Tạo header
    //            Row headerRow = sheet.createRow(0);
    //            for (int i = 0; i < headers.length; i++) {
    //                Cell cell = headerRow.createCell(i);
    //                cell.setCellValue(headers[i]);
    //            }
    //
    //            // Ghi dữ liệu
    //            int rowIdx = 1;
    //            for (LogisticProjection data : logisticList) {
    //                Row row = sheet.createRow(rowIdx++);
    //                int indexCell = 0;
    //
    //                setCell(row, indexCell++, data.getLocationId());
    //                setCell(row, indexCell++, data.getLocationName());
    //
    //                setCell(row, indexCell++, data.getFfmId());
    //                setCell(row, indexCell++, data.getFfmName());
    //                setCell(row, indexCell++, data.getLmId());
    //                setCell(row, indexCell++, data.getLmName());
    //                setCell(row, indexCell++, data.getWhId());
    //                setCell(row, indexCell++, data.getWhShortname());
    //            }
    //
    //            workbook.write(out);
    //            return new ByteArrayInputStream(out.toByteArray());
    //
    //        } catch (Exception e) {
    //            throw new RuntimeException("Export Excel error", e);
    //        }
    //    }
    //
    //    /** Helper method để tránh NullPointerException khi set cell */
    //    private void setCell(Row row, int index, Object value) {
    //        if (value == null) {
    //            row.createCell(index).setCellValue("");
    //        } else if (value instanceof Number) {
    //            row.createCell(index).setCellValue(((Number) value).doubleValue());
    //        } else {
    //            row.createCell(index).setCellValue(value.toString());
    //        }
    //    }
    //}
