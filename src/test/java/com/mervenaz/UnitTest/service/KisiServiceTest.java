package com.mervenaz.UnitTest.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.when;
import java.util.Arrays;
import java.util.Collections;
import com.mervenaz.UnitTest.dto.KisiDto;
import com.mervenaz.UnitTest.entity.Kisi;
import com.mervenaz.UnitTest.repository.AdresRepository;
import com.mervenaz.UnitTest.repository.KisiRepository;



@ExtendWith(MockitoExtension.class)
class KisiServiceTest {
    private KisiDto kisiDto;
    @BeforeEach
    void setUp() {
        kisiDto = new KisiDto();
        kisiDto.setAdi("Ayşe");
        kisiDto.setSoyadi("Yılmaz");
        kisiDto.setAdresler(Arrays.asList("Adres-1", "Adres-2"));
    }
    @Mock
    KisiRepository kisiRepository;

    @Mock
    AdresRepository adresRepository;

    @InjectMocks
    KisiService kisiService;

    @Test
    void TestSaveKisiDto() {
        // Arrange
        when(kisiRepository.save(any(Kisi.class))).thenAnswer(invocation -> {
            Kisi kisi = invocation.getArgument(0);
            kisi.setId(1L); // ID'yi simüle ediyoruz
            return kisi;
        });

        when(adresRepository.saveAll(anyList())).thenReturn(Collections.emptyList());

        // Act
        KisiDto result = kisiService.save(kisiDto);

        // Assert
        assertAll(
                () -> assertNotNull(result),
                () -> assertEquals(1L, result.getId()),
                () -> assertEquals("Ayşe", result.getAdi()),
                () -> assertEquals("Yılmaz", result.getSoyadi()),
                () -> assertEquals(2, result.getAdresler().size())
        );
    }

}