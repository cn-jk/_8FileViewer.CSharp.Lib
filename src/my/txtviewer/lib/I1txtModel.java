/**
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package my.txtviewer.lib;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Path;
import java.util.List;

/**
 *
 * @author user4
 
 2024-05-10
 я переименновал интерФасе IFileManager на I1txtModel
 */
public interface I1txtModel {
    
    public final static String OooUps = "O-o-o-ups!";
    public final static String SORRY =  "Sorry, Vыbrannый фail ne suщestvuet!";

    
    public abstract String FindMeString(String filePath, String string_for_search, String charSet); // No
    // public abstract String  GetFind(    String filePath, byte[] string_for_search); // No
    
    public abstract String GetContent(  String filePath); // Yes
    
    public abstract String GetSymbolContent(String filePath, Charset encoding);
    public abstract String GetSymbolContent(String filePath, Charset encoding, byte Nom_Of_String);
    
    public abstract String GetHexContent(   String filePath); // Yes  //, byte Convert_from_String_Of_symbols_to_String_Of_Hex_codes_
    public abstract String GetHexContent(   String filePath, byte _byStream);
    public abstract String GetHexContent(   String filePath, Charset encoding, byte Nom_Of_String); // Yes  //, byte Convert_from_String_Of_symbols_to_String_Of_Hex_codes_
    
//    public abstract String GetSection(  String filePath, Charset encoding); // 2024-06-10 <<<<<<<<<<<<<<<<<<<
//    public abstract String GetSection(  String filePath, Charset encoding, byte Nom_Of_String); // 2024-06-10 <<<<<<<<<<<<<<<<<<<
    
    public abstract String GetFileInfo(     String filePath); // No

    public abstract String  GetChoose(  String fileType); // Yes
    public abstract boolean IsExist(    String filePath); // Yes
    public abstract int GetSymbolCount( String content ); // Yes
    public abstract int GetSymbolCount( String filePath, int i); // Yes
    public abstract int GetLinesCount(  String filePath, int i); // Yes
    
    /**
    2024-05-24--public abstract String GetFieldsList(String filePath); // No
    * 
    private abstract byte[] GetBytes    (String filePath); // Yes
    private abstract byte[] GetBytes    (String filePath, String CurrentCharset); // Yes
    private abstract String GetDBFHead  (String filePath);  
    private abstract String Get???????  (String filePath);
    */ 
}
