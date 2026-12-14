package co.com.sqa.petstore;
import org.apache.poi.ss.usermodel.*; import java.io.*; import java.util.*;
public final class ExcelDataReader { private ExcelDataReader(){}
 public static Map<String,UserData> read(String resource) {
  try(InputStream in=ExcelDataReader.class.getResourceAsStream(resource); Workbook wb=WorkbookFactory.create(Objects.requireNonNull(in))){
   Sheet s=wb.getSheetAt(0); Map<String,UserData> data=new LinkedHashMap<>();
   for(int i=1;i<=s.getLastRowNum();i++){ Row r=s.getRow(i); if(r==null) continue;
    DataFormatter f=new DataFormatter(); String key=f.formatCellValue(r.getCell(0));
    data.put(key,new UserData((long)r.getCell(1).getNumericCellValue(),f.formatCellValue(r.getCell(2)),f.formatCellValue(r.getCell(3)),f.formatCellValue(r.getCell(4)),f.formatCellValue(r.getCell(5)),f.formatCellValue(r.getCell(6)),f.formatCellValue(r.getCell(7)),(int)r.getCell(8).getNumericCellValue())); } return data;
  } catch(Exception e){ throw new IllegalStateException("No fue posible leer los datos Excel",e); } } }
