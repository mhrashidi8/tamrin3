package com.luv2code.junitdemo;

import org.junit.jupiter.api.*;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


class DemoUtilsTest {


    DemoUtils demoUtils;

    @BeforeEach
    void setDemoUtils(){
        demoUtils = new DemoUtils();
    }

    @Test
   @DisplayName("test equl and not equls")
    void testequlandnotequls(){
        System.out.println("testequlandnotequls");
       assertEquals(6 , demoUtils.add(2, 4),"2+4 mishe 6");
       assertNotEquals(6 , demoUtils.add(8 , 2),"8 + 2 nabayd 6 beshe");

    }
    @Test
  @DisplayName("test String")
    void testString() {
        System.out.println("testString");
        String str1 = null;
        String str2 = "lovr";

        assertNull(demoUtils.checkNull(str1) , "Object bayad nuul hast");
        assertNotEquals(demoUtils.checkNull(str2), "Object null nabashe");
    }

    @Test
    void equlsstring(){

        String str = "Luv2Code Academy";

        assertSame(demoUtils.getAcademy(),demoUtils.getAcademy(), "mosavi hastan");
        assertSame(str,demoUtils.getAcademy(),"mosavi hastan");


    }

    @DisplayName("test True false")
    @Test
    void testruefalse (){

        int nomreone= 10;
        int nomretwo= 5;

        assertTrue(demoUtils.isGreater(nomreone,nomretwo));
        assertFalse(demoUtils.isGreater(nomretwo , nomretwo));
    }

    @Test
    @DisplayName("test assertIterableEquals")
    void testassertIterableEquals(){

        List<String> thelist = List.of("luv", "2", "code");

        assertIterableEquals(thelist,demoUtils.getAcademyInList());

    }
    @Test
    @DisplayName("test array")
    void testarray() {

        String[] array = {"A", "B", "C"};
        assertArrayEquals(array , demoUtils.getFirstThreeLettersOfAlphabet());

    }

    @DisplayName("test throw")
    @Test
    void testthrow(){

        assertThrows(Exception.class,()->{demoUtils.throwException(-1);},"massage");
        assertDoesNotThrow(()->{demoUtils.throwException(5);},"massage");

    }
    @DisplayName("timeout")
    @Test
    void testtime(){
        assertTimeoutPreemptively(Duration.ofSeconds(5),()->{demoUtils.checkTimeout();},"masage");

    }
}






