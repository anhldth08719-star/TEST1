package Bai1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class b1test {
    b1 b=new b1();
    @BeforeEach
    public void set(){
        b=new b1();
    }
    @Test
    public void testkwhnhohon0(){
        assertThrows(IllegalArgumentException.class,()->b.tinhdien(-1));
    }
    @Test
    public void testkwhbang0trave1800(){
        assertEquals(1800,b.tinhdien(50));
    }
    @Test
    public void testkwhbang100trave2000(){
        assertEquals(2000,b.tinhdien(100));
    }
    @Test
    public void testkwhbang101trave2500(){
        assertEquals(2500,b.tinhdien(101));
    }
    @Test
    public void testkwhbang250trave2500(){
        assertEquals(2500,b.tinhdien(250));
    }
}
