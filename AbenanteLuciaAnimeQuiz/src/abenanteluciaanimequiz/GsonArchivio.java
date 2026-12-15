/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package abenanteluciaanimequiz;
import java.util.*;
/**
 *
 * @author abenante.lucia
 */
public interface GsonArchivio {
  List<Anime> deserializza(String json);
    
  String serializza(List<Anime> dati);

}
