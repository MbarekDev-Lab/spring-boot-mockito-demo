package com.mbarekDev.mokito_demo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SomeBusinessImplTest {

    @Mock
    private SomeBusnessImp.DataService dataServiceMock;

    @InjectMocks
    private SomeBusnessImp someBusinessImpl;

    @Test
    public void testFindTheGreatestFromAllData() {
        // Given
        int[] testData = {25, 15, 30, 45, 50};
        when(dataServiceMock.retrieveData()).thenReturn(testData);

        // When
        int result = someBusinessImpl.findTheGreatestFromAllData();

        // Then
        assertEquals(50, result);
    }

    @Test
    public void testFindTheGreatestFromAllData_WithNegativeNumbers() {
        // Given
        int[] testData = {-10, -5, -30, -45, -1};
        when(dataServiceMock.retrieveData()).thenReturn(testData);

        // When
        int result = someBusinessImpl.findTheGreatestFromAllData();

        // Then
        assertEquals(-1, result);
    }

    @Test
    public void testFindTheGreatestFromAllData_WithSingleElement() {
        // Given
        int[] testData = {42};
        when(dataServiceMock.retrieveData()).thenReturn(testData);

        // When
        int result = someBusinessImpl.findTheGreatestFromAllData();

        // Then
        assertEquals(42, result);
    }

    @Test
    public void testFindTheGreatestFromAllData_WithEmptyArray() {
        // Given
        int[] testData = {};
        when(dataServiceMock.retrieveData()).thenReturn(testData);

        // When
        int result = someBusinessImpl.findTheGreatestFromAllData();

        // Then
        assertEquals(Integer.MIN_VALUE, result);
    }
}
