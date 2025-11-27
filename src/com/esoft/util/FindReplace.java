package com.esoft.util;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.net.URLEncoder;

public class FindReplace {
	private List<File> files = new ArrayList<File>();
	
	 public List<File> getFiles() {
		return files;
	}

	public void setFiles(List<File> files) {
		this.files = files;
	}

	public void walk( String path ) {

	        File root = new File( path );
	        File[] list = root.listFiles();

	        if (list == null) return;

	        for ( File f : list ) {
	            if ( f.isDirectory() ) {
	                walk( f.getAbsolutePath() );
	                //System.out.println( "Dir:" + f.getAbsoluteFile() );
	            }
	            else {
	            	if(f.getName().endsWith("html")){

		                
		                if(f.getName().endsWith("oneVideo.html")){
		                	System.out.println( "File:" + f.getAbsoluteFile() );
		                	files.add(f);
		                }
	            	}
	            }
	        }
	    }

	 public  void replaceFileString(String oldStr, String newStr, File f) throws IOException {
		 Path path = Paths.get(f.getAbsolutePath());
		 Charset charset = StandardCharsets.UTF_8;
		 String content = new String(Files.readAllBytes(path), charset);
		 content = content.replaceAll(oldStr, newStr);
		 Files.write(path, content.getBytes(charset));
		}
	    public static void main(String[] args) {
	    	FindReplace fw = new FindReplace();
	        fw.walk("C:\\My Projects\\ipnetunivui\\src\\app\\pages" );
	        for(File f:fw.getFiles()){
	        	try {
					//fw.replaceFileString("localhost:8080/ukadtogo", "www.arelbou.com", f);
					//fw.replaceFileString("www.arelbou.com", "localhost:8080/ukadtogo", f);
					//fw.replaceFileString("com.ukad", "com.esoft", f);
	        		fw.replaceFileString(f);
	        		
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	        }
	    }
	    
	 
		 public  void replaceFileString(File f) throws IOException {
			 Path path = Paths.get(f.getAbsolutePath());
			 Charset charset = StandardCharsets.UTF_8;
			 String content = new String(Files.readAllBytes(path), charset);
			   //content = URLEncoder.encode(content.toString(),"UTF-8;");
			 content= org.apache.commons.lang3.StringUtils.stripAccents(content);
			 /*content.replaceAll("À","&Agrave;");
			 content.replaceAll("à","&agrave;");
			 content.replaceAll("Â","&Acirc;");
			 content.replaceAll("â","&acirc;");
			 content.replaceAll("Æ","&AElig;");
			 content.replaceAll("æ","&aelig;");
			 content.replaceAll("Ç","&Ccedil;");
			 content.replaceAll("ç","&ccedil;");
			 content.replaceAll("È","&Egrave;");
			 content.replaceAll("è","&egrave;");
			 content.replaceAll("É","&Eacute;");
			 content.replaceAll("é","&eacute;");
			 content.replaceAll("Ê","&Ecirc;");
			 content.replaceAll("ê","&ecirc;");
			 content.replaceAll("Ë","&Euml;");
			 content.replaceAll("ë","&euml;");
			 content.replaceAll("Î","&Icirc;");
			 content.replaceAll("î","&icirc;");
			 content.replaceAll("Ï","&Iuml;");
			 content.replaceAll("ï","&iuml;");
			 content.replaceAll("Ô","&Ocirc;");
			 content.replaceAll("ô","&ocirc;");
			 content.replaceAll("Œ","&OElig;");
			 content.replaceAll("œ","&oelig;");
			 content.replaceAll("Ù","&Ugrave;");
			 content.replaceAll("ù","&ugrave;");
			 content.replaceAll("Û","&Ucirc;");
			 content.replaceAll("û","&ucirc;");
			 content.replaceAll("Ü","&Uuml;");
			 content.replaceAll("ü","&uuml;");
			 content.replaceAll("«","&laquo;");
			 content.replaceAll("»","&raquo;");
			 content.replaceAll("€","&euro;");  */
			 Files.write(path, content.getBytes(charset));
			}
}
