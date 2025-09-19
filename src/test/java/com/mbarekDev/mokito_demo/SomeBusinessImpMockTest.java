package com.mbarekDev.mokito_demo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SomeBusinessImpMockTest {

    @Test
    public void testFindTheGreatestFromAllData() {
        SomeBusnessImp.DataService dataServiceMock = mock(SomeBusnessImp.DataService.class);
        when(dataServiceMock.retrieveData()).thenReturn(new int[] { 10, 20, 30, 40, 50 });
        SomeBusnessImp business = new SomeBusnessImp();
        business.setDataService(dataServiceMock);
        int result = business.findTheGreatestFromAllData();
        assertEquals(50, result);
    }
}
