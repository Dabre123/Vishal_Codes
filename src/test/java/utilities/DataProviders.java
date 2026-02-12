package utilities;

import org.testng.annotations.DataProvider;

import java.io.IOException;

public class DataProviders {

    @DataProvider(name="LogINData")
    public String [][] getData() throws IOException
    {
      String Path=".\\testData\\Opencart_LoginData.xlsx";

      ExcelUtility Xlutil=new ExcelUtility(Path);

      int totalRow=Xlutil.getRowCount("Sheet1");
      int totalcol=Xlutil.getCellCount("Sheet1",1);

      String logInData[][] =new String [totalRow][totalcol];

      for(int i=1;i<=totalRow;i++)
      {
          for(int j=0;j<totalcol;j++)
          {
             logInData[i-1][j]= Xlutil.getCellData("Sheet1",i,j);
          }
      }

      return logInData;
    }
}
