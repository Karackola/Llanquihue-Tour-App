/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

import java.util.ArrayList;
import java.util.List;
import model.RutaGastronomica;
import model.PaseoLacustre;
import model.ExcursionCultural;
import model.ServicioTuristico;

/**
 * Gestiona la creacion de instancias de prueba
 * de  los diferentes servicios turisticos.
 * 
 * @author macbook
 */

public class GestorServicios {
    
    /**
     * Creas seis servicios turisticos de diferentes categorias.
     * 
     * @return arreglo de servicios turisticos 
     */
    
    public List<ServicioTuristico> crearServicios() {
        List<ServicioTuristico> servicios = new ArrayList<>();
        
        servicios.add(new RutaGastronomica("Sabores de Frutillar", 3.0, 5));
        servicios.add(new RutaGastronomica("Sabores de Puerto Varas", 4.0, 7));
        
        servicios.add(new PaseoLacustre("Navegacion Llanquihue", 2.5, "Catamarán"));
        servicios.add(new PaseoLacustre("Paseo por Todos los Santos", 3.0, "Lancha"));
        
        servicios.add(new ExcursionCultural("Historia de Frutillar", 2.0, "Museo Colonial Alemán"));
        servicios.add(new ExcursionCultural("Patrimonio de Puerto Varas", 1.5, "Iglesia del Sagrado Corazón"));
        
        return servicios;
        
    }
}
