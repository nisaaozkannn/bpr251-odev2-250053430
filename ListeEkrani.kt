package com.hayriyenisaozkan.kitapligimcompose.ekranlar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.hayriyenisaozkan.kitapligimcompose.Kitap
import com.hayriyenisaozkan.kitapligimcompose.R
import com.hayriyenisaozkan.kitapligimcompose.bilesenler.KitapKarti

@Composable
fun ListeEkrani(
    kitaplar: List<Kitap>,
    turler: List<String>,
    seciliTur: String,
    onTurSecildi: (String) -> Unit,
    onKitapSecildi: (Int) -> Unit,
    onEkleTiklandi: () -> Unit,
    modifier: Modifier = Modifier
) {
    val gosterilenKitaplar = if (seciliTur == "Tumu") {
        kitaplar
    } else {
        kitaplar.filter { it.tur == seciliTur }
    }

    val toplamKitap = gosterilenKitaplar.size
    val okunanKitapSayisi = gosterilenKitaplar.count { it.okunanSayfa == it.sayfaSayisi }
    val okunanToplamSayfa = gosterilenKitaplar.sumOf { it.okunanSayfa }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        bottomBar = {
            Surface(
                tonalElevation = 2.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = stringResource(R.string.kimlik_satiri),
                    style = MaterialTheme.typography.bodySmall,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp)
                )
            }
        }
    ) { icBosluk ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(icBosluk)
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.liste_baslik),
                    style = MaterialTheme.typography.headlineSmall
                )
                Button(onClick = onEkleTiklandi) {
                    Text(text = stringResource(R.string.kitap_ekle))
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            val tumSecenekler = listOf("Tumu") + turler
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(tumSecenekler, key = { it }) { tur ->
                    val etiket = if (tur == "Tumu") {
                        stringResource(R.string.tumu)
                    } else {
                        tur
                    }
                    FilterChip(
                        selected = seciliTur == tur,
                        onClick = { onTurSecildi(tur) },
                        label = { Text(text = etiket) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = stringResource(
                    R.string.ozet_satiri,
                    toplamKitap,
                    okunanKitapSayisi,
                    okunanToplamSayfa
                ),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(10.dp))

            if (gosterilenKitaplar.isEmpty()) {
                Text(
                    text = stringResource(R.string.secimde_kitap_yok),
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(top = 24.dp)
                )
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(bottom = 12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(gosterilenKitaplar, key = { it.id }) { kitap ->
                        KitapKarti(
                            kitap = kitap,
                            onTikla = { onKitapSecildi(kitap.id) }
                        )
                    }
                }
            }
        }
    }
}
