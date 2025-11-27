/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package my.txtviewer.lib;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
//import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.function.Consumer;

import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.filechooser.FileSystemView;
/**
 *
 * @author user4
 */
public class txtFileManager implements I1txtModel {
    
    private Collection<Charset> $iso8859_5= Charset.availableCharsets().values(); //.toString();
/**
2024-06-24 
 [Big5, Big5-HKSCS, CESU-8, EUC-JP, EUC-KR, GB18030, GB2312, GBK, IBM-Thai, IBM00858, IBM01140, IBM01141, IBM01142, IBM01143, IBM01144, IBM01145, IBM01146, IBM01147, IBM01148, IBM01149, IBM037, IBM1026, IBM1047, IBM273, IBM277, IBM278, IBM280, IBM284, IBM285, IBM290, IBM297, IBM420, IBM424, IBM437, IBM500, IBM775, IBM850, IBM852, IBM855, IBM857, IBM860, IBM861, IBM862, IBM863, IBM864, IBM865, 

 >>IBM866 == CP866<<, IBM868, IBM869, IBM870, IBM871, IBM918, * ISO-2022-CN, ISO-2022-JP, ISO-2022-JP-2, ISO-2022-KR, ISO-8859-1, ISO-8859-13, ISO-8859-15, ISO-8859-16, ISO-8859-2, ISO-8859-3, ISO-8859-4,
 >>ISO-8859-5<<, ISO-8859-6, ISO-8859-7, ISO-8859-8, ISO-8859-9, JIS_X0201, JIS_X0212-1990,
 >>KOI8-R, KOI8-U<<, Shift_JIS, TIS-620,

 * US-ASCII,
 * UTF-16, UTF-16BE, UTF-16LE, UTF-32, UTF-32BE, UTF-32LE,
 
 >>UTF-8<<, windows-1250,
 >>windows-1251<<, windows-1252, windows-1253, windows-1254, windows-1255, windows-1256, windows-1257, windows-1258, windows-31j, x-Big5-HKSCS-2001, x-Big5-Solaris, x-euc-jp-linux, x-EUC-TW, x-eucJP-Open, x-IBM1006, x-IBM1025, x-IBM1046, x-IBM1097, x-IBM1098, x-IBM1112, x-IBM1122, x-IBM1123, x-IBM1124, x-IBM1129, x-IBM1166, x-IBM1364, x-IBM1381, x-IBM1383, x-IBM29626C, x-IBM300, x-IBM33722, x-IBM737, x-IBM833, x-IBM834, x-IBM856, x-IBM874, x-IBM875, x-IBM921, x-IBM922, x-IBM930, x-IBM933, x-IBM935, x-IBM937, x-IBM939, x-IBM942, x-IBM942C, x-IBM943, x-IBM943C, x-IBM948, x-IBM949, x-IBM949C, x-IBM950, x-IBM964, x-IBM970, x-ISCII91, x-ISO-2022-CN-CNS, x-ISO-2022-CN-GB, x-iso-8859-11, x-JIS0208, x-JISAutoDetect, x-Johab, x-MacArabic, x-MacCentralEurope, x-MacCroatian, x-MacCyrillic, x-MacDingbat, x-MacGreek, x-MacHebrew, x-MacIceland, x-MacRoman, x-MacRomania, x-MacSymbol, x-MacThai, x-MacTurkish, x-MacUkraine, x-MS932_0213, x-MS950-HKSCS, x-MS950-HKSCS-XP, x-mswin-936, x-PCK, x-SJIS_0213, x-UTF-16LE-BOM, X-UTF-32BE-BOM, X-UTF-32LE-BOM, x-windows-50220, x-windows-50221, x-windows-874, x-windows-949, x-windows-950, x-windows-iso2022jp]
 */
    final private String  $CharsetName = "ISO-8859-5"; // "KOI8-R" "KOI8-U" "US-ASCII"
    final private Charset $DefaultCharset = Charset.forName($CharsetName);
        /**
         * 2024-06-04
         * File presented in txtViewer
         */
    private final int MINIMAL_number_a_lines_in_section = 200;
    private final int MAXIMUM_number_a_sections_for_presented_file_in_txtViewer = 5;
    private       int REALY_number_a_lines_in_section = 200;
    private       int REALY_number_a_sections_for_presented_file_in_txtViewer = 5;
    
  
    private byte[] GetBytes(String filePath) {       
        /**
        * variant 2
        */
        Path $path = Paths.get(filePath);
 
        byte[] $array = {};
        try {
            $array = Files.readAllBytes($path);
            //$array = Files.readAllLines($path, CurrentCharset);
        } catch (IOException ex) {
            Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
        }
        return $array;
    }

    @Override
    public String GetChoose(String fileType) {
            /**
             * 2024-05-10  
             * Look mkyong.com
             */
            final String $ALL_FILES = "All Files"; // "Other";
            final String $NOT_CHOOSE_FILE = "You not choose any file";
            //String $FileType = this.j02CB_FileType.getSelectedItem().toString();
            final String $FILETYPE =  fileType;
            final JFileChooser $JFC = new JFileChooser(FileSystemView.getFileSystemView().getHomeDirectory());

            {{
                if ($FILETYPE.equalsIgnoreCase($ALL_FILES) == false) {

                        FileNameExtensionFilter filter = new FileNameExtensionFilter($FILETYPE, $FILETYPE);
                        /** 
                         * 2024-05-10
                         * Ochiщаем(!) список расширений файлов (txt, dbf, mp4, jpg, pdf)
                         */
                        javax.swing.filechooser.FileFilter[]  $fc = $JFC.getChoosableFileFilters();               
                        for (javax.swing.filechooser.FileFilter f : $fc) { $JFC.removeChoosableFileFilter(f); }
                        /** 
                         * 2024-05-10
                         * Dobavляем только один(!) элемент в список расширений файлов из (txt, dbf, mp4, jpg, pdf)
                         */
                        $JFC.addChoosableFileFilter(filter);
            }}}
            /** 
             * 2024-05-10
             * Фиксируем выбранный файл
             */
            int returnValue = $JFC.showOpenDialog(null); // 2024-05-10  int returnValue = jfc.showSaveDialog(null);
            if (returnValue == JFileChooser.APPROVE_OPTION) {
                    File selectedFile = $JFC.getSelectedFile();
                    return (selectedFile.getAbsolutePath());
            }
            return $NOT_CHOOSE_FILE;
    }

    @Override
    public boolean IsExist(String filePath) {
        /**
         * 1).
         * 2024-06-04
         * Tested is file?
         */
        boolean isExist = (new File(filePath)).exists();
        /**
         * 2024-06-24
        if (isExist == true) {{
            this.PaginationFile(filePath);
        }}
        */
        return isExist;
    }

    @Override
    public int GetSymbolCount(String content) {
        return  content.length();
    }
    
    @Override
    public int GetSymbolCount(String filePath, int i) {

        final Path  $path = Paths.get(filePath);        
              long  $TotalNumber_Bytes_in_file = 0;
        
        try {
                $TotalNumber_Bytes_in_file = Files.size($path);
                
//                this.TotalNumber_Lines_in_file = Files.lines($path).count();
//                Stream StreamLines = null;        
//                StreamLines = Files.lines(this.path);   this.TotalNumber_Lines_in_file = StreamLines.count();
                
            } catch (IOException ex) {
                Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
        }
        return (int)$TotalNumber_Bytes_in_file;
    }
    
    @Override
    public int GetLinesCount(String filePath, int i) {

        final Path   $path = Paths.get(filePath);        
        long   $TotalNumber_Lines_in_file = 0;
        
        try {
                //>>$TotalNumber_Lines_in_file = Files.lines($path).count();
                $TotalNumber_Lines_in_file = Files.lines($path, $DefaultCharset).count();
                
//                TotalNumber_Bytes_in_file = Files.size(this.path);
                
            } catch (IOException ex) {
                Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
        }
        return (int)$TotalNumber_Lines_in_file;
    }

    @Override
    public String GetContent(String filePath) {
        
        Path $path = Paths.get(filePath);
        String $content = "";
        try {
            $content = Files.readString($path);
        } catch (IOException ex) {
            Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
        }
        return $content;
    }
    /**
     * 2024-05-10
     * 
     * @param   _filePath
     * @return 
     */
    @Override
    public String GetHexContent(String _filePath) {
        
        final byte[] array = this.GetBytes(_filePath);
        
        final StringBuilder $Builder = new StringBuilder();
        
        String $delimiter = " ";
        String $Hex; // = "";
        int $k = 1;
        
        for (byte $b : array) {

                $Hex = this.MakeString($b);
                $Hex = String.format("%s%s", $Hex, $delimiter);
                $Builder.append($Hex);
                
                $delimiter = " ";  // 2024-05-10  --->  " "    " | "    "/n"
                
                $k += 1;
                
                if ($k ==16) { $delimiter = "\n";   $k = 0;} // i = 0;}
                if ($k == 8) { $delimiter = " | ";}          // i = 0;}               
                
        }
        return $Builder.toString().toUpperCase();
    }
    /**
     * 2024-05-24
     * 
     * @param   _filePath
     * @param   _byStream
     * @return 
     */
    @Override
    public String GetHexContent(String _filePath, byte _byStream) {
                /**
                * 
                * 2nd variant  --   Yes Stream
                */
            final Path $path = Paths.get(_filePath);
            final int bt[] = {1 }; // prochitanny byte
            final int NU[] = {2 }; // numeraцiя cтpok, a ne predlozheniy
            final String $delimiter = " ";
            
            String result = I1txtModel.OooUps; //"O-o-o-ups!";
            Stream<Integer> streamGenerator = null; Stream.of(-1);
            
            try (InputStream file = Files.newInputStream($path)) {
                    /**
                    * Inicialization stream from file
                    */
                    streamGenerator =
                        Stream.generate(() -> {
                                try {
                                    bt[0] = file.read();
                                }
                                catch (IOException ioEx) {
                                    Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ioEx);
                                }
                                return bt[0];
                        })
                        .takeWhile(id -> (id > 0));
            //        
            // streamGenerator.filter(id -> id > -1).limit(10).forEachOrdered(System.out::println); 
            // .flatMap(id -> Stream.ofNullable(id))
            // .takeWhile(id -> (id > 0) && !(id.equals(null)))
            //
            /**
             * Make full string
             */            
            result = streamGenerator
                    .map(id -> String.format("%02x", id))
                    .map(st -> {
                        return ((st.equalsIgnoreCase("0A")) 
                                ? (this.initNewLine(st, NU[0]++))
                                : st); 
                    })
                    .collect(Collectors.joining($delimiter));
            }
            catch (IOException ex) {
                Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
            }            
            /**
             * return -- if the file is empty
             */
            if (result.isEmpty()) return "Rezul`tat pustoy !!";
            
            int $length =
            result.length()- $delimiter.length()- "1234".length()- $delimiter.length()- "|".length(); // "0A".length()- 
//                    -"%s\n%4d |".concat($delimiter).length() + 1;
            result = result.substring(0, $length);
            
            return String.format("%4d%s|%s",1, $delimiter, $delimiter).concat(result);
    }
    /**
     * 
     * @param _st
     * @param _numberLine
     * @return _0A
     *         1234_|_
     */
    private String initNewLine(String _st, int _numberOfLine) {
            final String $delimiter = " ";
            final String result = String.format("%s\n%4d%s|", _st, _numberOfLine, $delimiter);
            return result;
            // final String result = String.format("%s\n%4d |%s", $delimiter, _st, _numberOfLine);
            // "\t";
    }
    /**
     * 
     * @param _filePath
     * @param encoding
     * @param Nom_Of_String
     * @return 
     */
    @Override
    public String GetHexContent(String _filePath, Charset encoding, byte Nom_Of_String) { //, byte hex2
        String result = "O-o-o-ups!";
                /**
                * 
                * 2nd variant  --   Yes Stream
                */
            final Path $path = Paths.get(_filePath);
            final byte[] array = this.GetBytes(_filePath);
            
            final StringBuilder $strBld = new StringBuilder();
            String $xHex = "";
            final int _NUMBER[] = {1};

        int $length = 0;
    {{ 
        $xHex = String.format("%4d | ", _NUMBER[0]++);
        $strBld.append($xHex);
    for (byte b : array) { 
        
    
    if (b == (byte)10) {
        
        $strBld.append(" 0A");
        $length = $strBld.length();
        
        $strBld.append("\n");
        
        $xHex = String.format("%4d | ", _NUMBER[0]++);
        $strBld.append($xHex);
        continue;
    }
    
    $xHex = String.format("%s%s", " ",this.MakeString(b));
    $strBld.append($xHex);
        
    }
    }}
    return $strBld.substring(0, $length).toUpperCase();
    }    
    /**
     * 
     * @param symbolString
     * @return 
     */
    private String KonvertSymbolStringToHexString(String symbolString) {
                String result = "O-oo-ooo-ups!";
                /**
                * 2nd variant  --   Yes Stream
                * method .chars() --> ploho rabotaet !!!   2024-06-24 
                */
//                result = symbolString.chars()
//                    .mapToObj(ch -> this.MakeString(ch))
//                    .collect(Collectors.joining(" ")); //.of(
//                return result;  //.toUpperCase();
                /**
                 *  1st variant
                 * 
                 *  NOT Stream !!
                 *
                 */ 
                byte[] _byte_Array = symbolString.getBytes();
                var _str_Builder   = new StringBuilder();
                String v0, v2; // = ""; 
                
                for (byte b : _byte_Array) {
                        v0 = MakeString(b);
                        v2 = String.format("%s%s", " ", v0);
                        _str_Builder.append(v2);
                }
                v2 = String.format("%s", _str_Builder.toString()); //, "\n");
                return v2.trim().toUpperCase();
    }
    /**
     * 
     * @param byte[] _bytes_Array
     * @return 
     */
    private String KonvertSymbolStringToHexString(byte[] _bytes_Array) {
                String result = "O-oo-ooo-ups!";
                /**
                 *  1st variant
                 * 
                 *  NOT Stream !!
                 */ 
                StringBuilder _str_Builder   = new StringBuilder();
                String v0, v2; // = ""; 
                
                for (byte b : _bytes_Array) {
                        v0 = MakeString(b);
                        v2 = String.format("%s%s", " ", v0);
                        _str_Builder.append(v2);
                }
                v2 = String.format("%s", _str_Builder.toString()); //, "\n");
                return v2.trim().toUpperCase();
    }
    
    private String MakeString  (byte b) {
        
                var $str = "0000";
                var $str2= String.format("%s%s", $str, Integer.toHexString((int)b));
                
                var $Hex = (new StringBuilder($str2)).reverse().substring(0, 2); 
                var $Hex2= new StringBuilder($Hex);
                
                return $Hex2.reverse().toString();        
                // return this.MakeString((int)b); // $Hex2.reverse().toString();
    }
    
    private String MakeString  (int b) {
        
                var $str = "0000";
                var $str2= String.format("%s%s", $str, Integer.toHexString((int)b));
                
                var $Hex = (new StringBuilder($str2)).reverse().substring(0, 2); 
                var $Hex2= new StringBuilder($Hex);
                
                return $Hex2.reverse().toString();
    }
        
    @Override
    public String GetSymbolContent(String filePath, Charset encoding) {

        final Path $path = Paths.get(filePath);
        String $content = "";
        
        try {
            $content= Files.readString($path, encoding);
        } catch (IOException ex) {
            Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
        }
        return $content;
    }
        
    @Override // <<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
    public String GetSymbolContent(String filePath, Charset encoding, byte Nom_Of_String) {
    //public String GetSymbolContent(String filePath, Charset encoding, skip, limit) {
            String result = "O-o-o-ups!";
                /**
                * 
                * 2nd variant  --   Yes Stream
                */
            final Path $path = Paths.get(filePath);
            final int _LIMIT = 10; //Integer.MAX_VALUE;
            final long _SKIP  = 10; //Integer.MAX_VALUE;
            final int _NUMBER[] = {(int)_SKIP + 1};
            
            try (Stream<String> streamFileReader = Files.lines($path, encoding)) {

                result = streamFileReader
                        .skip(_SKIP)
                        .limit(_LIMIT)
                        .map(st -> String.format("%4d | %s",_NUMBER[0]++,st))
                        .collect(Collectors.joining("\n"));

            } catch (IOException ex) {
                Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
            }
            return result;
    }

    @Override
    public String GetFileInfo(String filePath) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    /**
     * 
     * @param _filePath
     * @param _findMe
     * @param _charsetName
     * @return 
     */
    @Override
    public String FindMeString(String _filePath, String _findMe, String _charsetName) {
        
            String result = "";
            final String CURRENT_CHARSET = _charsetName; // 2024-05-24 -- Це encding(charset) поля(_view.j05TF_String_for_search) из формы
        
          try {
              //  Charset $encoding = Charset.forName(charSet);
                final byte[] $byteArray_for_search  = _findMe.getBytes(CURRENT_CHARSET);

              // FindMeString if you can !
              //result = this.FinderByScanner(filePath, byteArray_for_search, charsetName);
                result = this.FinderByStream(_filePath, $byteArray_for_search, CURRENT_CHARSET);

          } catch (UnsupportedEncodingException ex) {
              Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
          }
            return result;
    }
    /**
     * SCANNER -- java.util.Scanner
     * 
     * @param filePath
     * @param byteArray_for_search
     * @param charSetName
     * @return 
     */
    private String FinderByScanner(String _filePath, byte[] _byteArray_for_search, String _charsetName) {
                       
        String sFor_search = Arrays.toString(_byteArray_for_search).replace(", ", " ");
               sFor_search = sFor_search.replace("[", " ");
               sFor_search = sFor_search.replace("]", " ");

        StringBuilder result = new StringBuilder("Поиск--строки: "+Arrays.toString(_byteArray_for_search) +".\n Результат поиска:\n");
        
        try (Scanner sc = new Scanner(Paths.get(_filePath), _charsetName)) {            
            
            String sLine; // = "";
            String scannerLine; // = sc.nextLine().getBytes($charsetName);
            
            byte[] line; // = sc.nextLine().getBytes($charsetName);
            int counterMismatch = 0;
            int counterLine = 0;

            boolean gh;

            while (sc.hasNextLine()) {
                
                scannerLine = sc.nextLine();
                line = scannerLine.getBytes(_charsetName);
                counterLine += 1;

                sLine = Arrays.toString(line).replace(", ", " ");
                        sLine = sLine.replace("[", " ");
                        sLine = sLine.replace("]", " ");
                       
                gh = sLine.contains(sFor_search);

                if (gh == true) {
                    result.append(String.format("\n%3d-%3d-%s", ++counterMismatch, counterLine, scannerLine));
                }
            }
            
        } catch (FileNotFoundException ex) {
              Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
        } catch (UnsupportedEncodingException ex) {
              Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
              Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return result.toString();
    }    
    /**
     * STREAM -- java.util.stream.Stream
     * 
     * @param _filePath
     * @param _byteArray_for_search
     * @param _charSetName
     * @return 
     */
    private String FinderByStream(String _filePath, byte[] _byteArray_for_search, String _charsetName) {          
            
            final String sFor_search = this.KonvertSymbolStringToHexString(_byteArray_for_search);
            
            final String TITLE = String.format("\tПоиск строки: %s [encoding: %s].\n\tРезультат поиска:\n-----------------------------\n",  sFor_search, _charsetName);
            final String BOTTOM= String.format("\n%s\n%s",
            "-----------------------------",
            "Если результат нулевой, то попробуйtе смениtь Коdировку sимволоv(encoding/Charset)!");
                /**
                * 
                * 2nd variant  --   Yes Stream
                */
            final Path $path = Paths.get(_filePath);            
            final int _1NUMBER[] = {1};
            final int _0NUMBER[] = {0};
            final int _LIMIT = Integer.MAX_VALUE;
            
            String result = "";
            
            //try (Stream<String> streamFileReader = Files.lines($path)) {  // it is not work !!! 2024-05-24
            final Charset CHARSET = Charset.forName(_charsetName);
            try (Stream<String> streamFileReader = Files.lines($path, CHARSET)) { // ==>>-- ISO-8859-5 --
                
                    result = streamFileReader
                        .limit(_LIMIT)
                        .filter(st ->    _0NUMBER[0]++ >= 0)
                        .filter(sLine -> { return true == this.IsContain(sLine, sFor_search, _charsetName); })                            
                        .map(st ->       { return String.format("%4d | %4d | %s",_0NUMBER[0], _1NUMBER[0]++, st); })
                        .collect(Collectors.joining("\n"));

//                    result = streamFileReader
//                        .limit(_LIMIT)
//                        .filter(st -> _0NUMBER[0]++ >= 0)
//                        .filter(sLine -> this.IsContain(sLine, sFor_search, CURRENT_CHARSET) == true)                            
//                        .map(st -> String.format("%4d | %4d | %s",_0NUMBER[0], _1NUMBER[0]++, st))
//                        .collect(Collectors.joining("\n"));
                    
                    
            } catch (UnsupportedEncodingException ex) {
                    Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
            } catch (IOException ex) {
                    Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
            }
            result = (result.isEmpty()) ? BOTTOM : result;
        return String.format("%s%s", TITLE, result); //.toString();
    }
    /**
     * 
     * @param _Line
     * @param sFor_search
     * @param _charsetName
     * @return 
     */    
    private boolean IsContain(String _Line, String _For_search, String _charsetName) {
    // private boolean IsContain(String _Line, String sFor_search) { //, String _charsetName) {
            boolean result = true;
        try {
            
            //var line = _Line.getBytes();
            var line = _Line.getBytes(_charsetName);
            //byte[] line = _Line.getBytes(_charsetName);
            
            String sLine = this.KonvertSymbolStringToHexString(line);
            // String sLine = Arrays.toString(line).replace(", ", " ");
            // sLine = sLine.replace("[", " ");
            // sLine = sLine.replace("]", " ");
            
            result=sLine.contains(_For_search);
            
        } catch (Exception ex) {
            //} catch (UnsupportedEncodingException ex) {
            Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
        }
            return result;
    } 
}

    // <<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
              //if ($k == 8) { $delimiter = "\n";   $k = 0;} // i = 0;}
              //if ($k == 4) { $delimiter = " | ";}         // i = 0;}
              

//        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody

            //final String CHARSET_UTF8 = "UTF-8"; // 2024-05-24 -- Це encding(charset) поля(_view.j05TF_String_for_search) из формы
            //final String CHARSET_UTF16= "UTF-16"; // 2024-05-24 -- Це encding(charset) поля(_view.j05TF_String_for_search) из формы

              //byte[] byteArray_for_search8 = findMe.getBytes(CHARSET_UTF8);
              //byte[] byteArray_for_search16= findMe.getBytes(CHARSET_UTF16);


//        int $avail = Charset.availableCharsets().size();
//        var $charset = Charset.defaultCharset();
//        var $koi8 = Charset.defaultCharset();
//        var $iso8859_5= Charset.availableCharsets().values().toString();
//        var $win1251= Charset.defaultCharset();

//        try (Scanner sc = new Scanner(new File(filePath), charSetName)) {
//        }
//        try (Scanner sc = new Scanner(new FileReader(filePath))) {
//        }

//
//    private String GetDBFHead  (String filePath) {  
//        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
//    }

//    private String GetDBFList  (String filePath) {
//        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
//    }

//    @Override
//    public String GetFieldsList(String filePath) {
//        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
//    }    

//    /**
//     * 2024-05-10
//     * 
//     * public String GetContent(String filePath, short get_Table_Content_to_string_from_dbf_file_by_ArrayList)
//     * @param filePath
//     * @param s
//     * @return 
//     */
//    @Override
//    public String GetContent(String filePath, short s) {
//        
//        byte[] array = this.GetBytes(filePath);
//        
//        StringBuilder $Builder = new StringBuilder();
//        
//        var $delimiter = " ";
//        String $Hex; // = "";
//        var $k = 1;
//        
//        for (byte $b : array) {
//
//                $Hex = this.MakeString($b);
//                $Hex = String.format("%s%s", $Hex, $delimiter);
//                $Builder.append($Hex);
//                
//                $delimiter = " ";  // 2024-05-10  --->  " "    " | "    "/n"
//                
//                $k += 1;
//                
//              //if ($k == 8) { $delimiter = "\n";   $k = 0;} // i = 0;}
//              //if ($k == 4) { $delimiter = " | ";}         // i = 0;}
//              
//                if ($k ==16) { $delimiter = "\n";   $k = 0;} // i = 0;}
//                if ($k == 8) { $delimiter = " | ";}         // i = 0;}               
//                
//        }
//        return $Builder.toString().toUpperCase();
//    }

//        int $avail = Charset.availableCharsets().size();
//        var $charset = Charset.defaultCharset();
//        var $koi8 = Charset.defaultCharset();
//        var $iso8859_5= Charset.availableCharsets().values().toString();
//        var $win1251= Charset.defaultCharset();

                        
//                result = " " + symbolString.chars().map(c -> (c + 7)).sum();
//                result = " " + symbolString.getBytes().chars().map(c -> (c + 7)).sum();
//                symbolString.chars().mapToObj(ch -> this.MakeString(ch)).forEachOrdered(ch -> System.out.println(ch)); //.getBytes().chars().map(c -> (c + 7)).sum();
                
//                        .map(b -> { byte bb = (byte)b; return ("" + this.MakeString(bb));})
//                        .map(b -> this.MakeString(b))
//                        .collect(Collectors.joining("\n")); //.of(
                
//        .map(b -> this.MakeString("" + b))
//        .map(b -> this.MakeString((byte)b));
//                result = _buff_Reader.lines()
//                    .map(l -> this.KonvertSymbolStringToHexString(l))

/*
    @Override
    public String GetSection(String filePath, Charset encoding, byte Nom_Of_String) {
//    public String GetSection(String filePath, Charset encoding, String[] list) {
//    public String GetSection(String filePath, Charset encoding, long from, long to) {
//    public String GetSection(String filePath, Charset encoding, List<String> list) {

        final Path $path = Paths.get(filePath);
        StringBuilder $content = new StringBuilder("");
        
        List<String> $List = new ArrayList<>();
//        final List<Nom_Line_record> $Content_list = new ArrayList<>();
        
        final long $From   = 15; // final long $To = 50;
        final int $Limit_for_read= 50; // limit; ($To - $From);
        Stream<String> $StreamLines; // = Files.lines($path, encoding);            
        
        try {
//            $size = Files.size($path);
//            $size = ($size < 1024) ? 1024 : $size/2;
            
            $StreamLines = Files.lines($path, encoding);            
            int $NumberOfLines = (int)$StreamLines.count();
            
            $StreamLines = Files.lines($path, encoding);            
//            $StreamLines.skip($From).limit($Limit_for_read).forEach(l -> $content.append(l + "\n"));
//            $StreamLines.skip($From).limit($Limit_for_read).forEach(l -> $List.add(l));
            $List = $StreamLines.skip($From).limit($Limit_for_read).toList();
            
            for (int i = 0; i < $Limit_for_read; i++) {
                $content.append(($From+ i+ 1) + "|\t" + $List.get(i) + "\n");
            }
            
//            String[] $mainArray = new String[$Limit_for_read];
            
//            Arrays.fill($mainArray, "");
            
//            long $sizeList = ($NumberOfLines  < 1024) ? $NumberOfLines  : 1024; // : $linesTotal/2;
            
//            for (int i = $From; i < $To; i++) {
//                $mainArray[i] = "";
//            }
         
            
//            $content= Files.readString($path, encoding);
            
        } catch (IOException ex) {
            Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
        }
        return $content.toString();
    }

*/

        /**
        // variant 1
        //
        //        byte[] $array = new byte[(int)(new File(filePath)).length()];
        //        File $file = new File(filePath); 
        //        try (FileInputStream $stream = new FileInputStream($file)) {
        //            $stream.read($array);
        //        }
        */

// nnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnn
//    private void PaginationFile(String filePath) {
//            /**
//             * 2.)
//             * 2024-06-04
//             * Важлцва секция !!
//             * Цьому так подвийни лапкы {{ .. }}
//             */
//            var v0 = 0;
//            var $TotalNumber_Lines_in_file = this.GetLinesCount(filePath, 2);
//            var v2 = $TotalNumber_Lines_in_file;
//            var $1000 = ((this.MINIMAL_number_a_lines_in_section * this.MAXIMUM_number_a_sections_for_presented_file_in_txtViewer));
//
//            if ($TotalNumber_Lines_in_file <= $1000) {
//            //if (this.TotalNumber_Lines_in_file <= $1000) {
//
//                this.REALY_number_a_lines_in_section = this.MINIMAL_number_a_lines_in_section;
//
//                do {
//                        v0 += 1;
//                        v2 -= this.MINIMAL_number_a_lines_in_section;
//                } while (v2 > 0);
//
//                this.REALY_number_a_sections_for_presented_file_in_txtViewer = v0; //this.MAXIMUM_number_a_sections_for_presented_file_in_txtViewer;
//            }            
//            
//            if ($TotalNumber_Lines_in_file  > $1000) {
//
//                v0 =   this.MAXIMUM_number_a_sections_for_presented_file_in_txtViewer;
//                v2 =   $TotalNumber_Lines_in_file;
//
//                this.REALY_number_a_sections_for_presented_file_in_txtViewer=
//                            this.MAXIMUM_number_a_sections_for_presented_file_in_txtViewer;
//                
//                this.REALY_number_a_lines_in_section = (((int)v2 / v0));
//            }
//    }
//

    
//    private Record nom_line;
//    private Map<Integer, String> $content = new TreeMap<>();
//    private List<Record>         $content4= new ArrayList<>();
//    private Record[]             $content8= new Record[7]; // = Map<Integer, String> $content = new TreeMap<>();


//                streamFileReader
//                        .limit(_LIMIT)
//                        .filter(st -> _0NUMBER[0]++ >= 0)
//                        .filter(sLine -> { return true == this.IsContain(sLine, sFor_search, _charSetName); })                            
//                        .map(st -> { return String.format("%4d | %4d | %s",_0NUMBER[0], _1NUMBER[0]++, st); })
//                    .forEach(x -> System.out.println(x));

/**
       {{ // >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
        Path $path2 = Paths.get(filePath);
        try (InputStream file = Files.newInputStream($path2);) {
            int bt[] = {0};
            Stream<String> streamGenerated;
            
            streamGenerated = Stream
                .generate(() -> {
                    try {
                        bt[0] = file.read();
                    }
                    catch (IOException ex) {
                        Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    return bt[0]; })
                .filter(bt2 -> bt2 > -1)
//              .map((Integer bt4) -> String.format("0x%02x", bt4));
                
            String result =
            streamGenerated.skip(_SKIP).limit(_LIMIT).collect(Collectors.joining("\n"));
            
        }
        catch (IOException ex) {
            Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
        }
        }} // >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
*/

//                var $str = "0000";
//                var $str2= String.format("%s%s", $str, Integer.toHexString((int)b));
//                var $Hex = (new StringBuilder($str2)).reverse().substring(0, 2); 
//                var $Hex2= new StringBuilder($Hex);
//                return $Hex2.reverse().toString();

// String hj = GetHexContent(filePath, (byte)2);        

    /***************************************************************************
            
        try (Stream<String> streamFileReader = Files.lines($path, encoding)) {
//        try (Stream<String> streamFileReader = Files.lines($path)) {
//        try (FileReader _file_Reader = new Files(filePath)) { // try (BufferedReader _buff_Reader = new BufferedReader(_file_Reader)) {
//        try (FileReader _file_Reader = new FileReader(filePath)) { // try (BufferedReader _buff_Reader = new BufferedReader(_file_Reader)) {
//            BufferedReader _buff_Reader = new BufferedReader(_file_Reader);            
            final int _LIMIT = Integer.MAX_VALUE;
            result = streamFileReader
                    .limit(_LIMIT)
                    .map(l -> this.KonvertSymbolStringToHexString(l))
//                    .map(st -> String.format("%4d | %s",_NUMBER[0]++,st))
                    .collect(Collectors.joining("\n")); //.of(

        } catch (IOException ex) {
            Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
        }
         
        return result; //.toUpperCase();
        
        ************************************************************************ 
        */       
                /**
                 *  1st variant
                 * 
                 *  NOT Stream !!
                 * 
            StringBuilder _Builder= new StringBuilder();
            String _symb_Line, _hex_Line;
            while ((_symb_Line = _buff_Reader.readLine()) != null) {
                _hex_Line = this.KonvertSymbolStringToHexString(_symb_Line);
                _Builder.append("\n" +_hex_Line);
            }
        return _Builder.toString(); //.toUpperCase();
    */


//            StringBuilder _Builder= new StringBuilder();
//            String _symb_Line, _hex_Line;
//                ;
//        try (FileReader _file_Reader = new FileReader(filePath)) { // try (BufferedReader _buff_Reader = new BufferedReader(_file_Reader)) {
//            BufferedReader _buff_Reader = new BufferedReader(_file_Reader);
//            while ((_symb_Line = _buff_Reader.readLine()) != null) {
//                _hex_Line = this.KonvertSymbolStringToHexString(_symb_Line);
//                _Builder.append("\n" +_hex_Line);
//            }
//        } catch (IOException ex) {
//            Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
//        }
//        return _Builder.toString(); //.toUpperCase();