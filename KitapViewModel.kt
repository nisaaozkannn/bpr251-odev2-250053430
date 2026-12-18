package com.hayriyenisaozkan.kitapligimcompose

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class KitapViewModel : ViewModel() {
    val kitaplar = mutableStateListOf(
        Kitap(1, "Kucuk Prens", "Antoine de Saint-Exupery", "Roman", 120, 0, null),
        Kitap(2, "1984", "George Orwell", "Bilim Kurgu", 328, 0, null),
        Kitap(3, "Simyaci", "Paulo Coelho", "Roman", 184, 90, null),
        Kitap(4, "Sapiens", "Yuval Noah Harari", "Tarih", 443, 210, null),
        Kitap(5, "Suclar ve Cezalar", "Fyodor Dostoyevski", "Roman", 680, 680, 5),
        Kitap(6, "Tufek, Mikrop ve Celik", "Jared Diamond", "Tarih", 450, 450, 4),
        Kitap(7, "Vakif", "Isaac Asimov", "Bilim Kurgu", 255, 110, null),
        Kitap(8, "Hayvan Ciftligi", "George Orwell", "Bilim Kurgu", 152, 152, 5)
    )

    var seciliTur by mutableStateOf("Tumu")

    private var sonrakiId = 9

    fun kitapBul(id: Int): Kitap? {
        for (kitap in kitaplar) {
            if (kitap.id == id) {
                return kitap
            }
        }
        return null
    }

    fun kitapEkle(ad: String, yazar: String, tur: String, sayfaSayisi: Int): Int {
        val yeniId = sonrakiId
        sonrakiId = sonrakiId + 1
        val yeniKitap = Kitap(
            id = yeniId,
            ad = ad.trim(),
            yazar = yazar.trim(),
            tur = tur,
            sayfaSayisi = sayfaSayisi,
            okunanSayfa = 0,
            puan = null
        )
        kitaplar.add(yeniKitap)
        return yeniId
    }

    fun okunanSayfaGuncelle(id: Int, yeniSayfa: Int) {
        for (i in kitaplar.indices) {
            val eski = kitaplar[i]
            if (eski.id == id) {
                val yeniPuan = if (yeniSayfa < eski.sayfaSayisi) null else eski.puan
                kitaplar[i] = eski.copy(
                    okunanSayfa = yeniSayfa,
                    puan = yeniPuan
                )
                break
            }
        }
    }

    fun puanVer(id: Int, yeniPuan: Int) {
        for (i in kitaplar.indices) {
            val eski = kitaplar[i]
            if (eski.id == id && eski.okunanSayfa == eski.sayfaSayisi) {
                kitaplar[i] = eski.copy(puan = yeniPuan)
                break
            }
        }
    }

    fun kitapSil(id: Int) {
        for (i in kitaplar.indices) {
            if (kitaplar[i].id == id) {
                kitaplar.removeAt(i)
                break
            }
        }
    }
}
