import java.io.*;
class ReadWriteOperationCharacterFormat
{
	public static void main(String[] args)throws Exception
    {
		FileInputStream Fis = new FileInputStream("raja.txt");
		FileOutputStream Fos = new FileOutputStream("rani.txt");

		int ch;
		while((ch=Fis.read())!=-1){
			Thread.sleep(1000);
			System.out.println((char)ch);
			Fos.write(ch);
		}
	}
}