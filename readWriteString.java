import java.io.*;
class ReadWriteOperationStringFormat
{
	public static void main(String[] args)throws Exception
    {
    	BufferedReader br = new BufferedReader(new FileReader("text1.txt"));
    	BufferedWriter bw = new BufferedWriter(new FileWriter("text2.txt"));

    	String text;
    	while((text=br.readLine())!=null){
    		Thread.sleep(100);
    		System.out.println(text);
    		bw.write(text+"\n");
    	}
    	br.close();
    	bw.close();
    }
 }