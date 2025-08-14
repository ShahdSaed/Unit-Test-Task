/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import java.util.Map;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

/**
 *
 * @author Shahd
 */

public class MockitoTest {

    @Test void test() {
    Map map = mock(Map.class);

    map.put("k", "v");

    when(map.get("k"))
            .thenReturn("ABC")
            .thenReturn("XYZ");

    System.out.println(map.get("k"));
    System.out.println(map.get("k"));


    final int counter = 0;
    when(map.get(any()))
            .thenAnswer(iom -> {
                String key = iom.getArgument(0, String.class);
                return "VALUE_OF_" + (counter);
            });

    System.out.println(map.get("A"));
    System.out.println(map.get("B"));
    System.out.println(map.get("C"));

    verify(map).put(eq("k"), any());

    verify(map, times(2)).put(eq("k"), any());
    verifyNoInteractions(map);

    }

}

