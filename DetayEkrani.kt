package com.hayriyenisaozkan.kitapligimcompose.ekranlar

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.hayriyenisaozkan.kitapligimcompose.Kitap
import com.hayriyenisaozkan.kitapligimcompose.R
import com.hayriyenisaozkan.kitapligimcompose.bilesenler.PuanSecici

@Composable
fun DetayEkrani(
    kitap: Kitap?,
    onSayfaGuncelle: (Int) -> Unit,
    onPuanVer: (Int) -> Unit,
    onSil: () -> Unit,
    onGeri: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    Scaffold(
        modifier = modifier.fillMaxSize()
    ) { icBosluk ->
        if (kitap == null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(icBosluk)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = stringResource(R.string.kitap_bulunamadi),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.error
                )
                OutlinedButton(onClick = onGeri) {
                    Text(text = stringResource(R.string.geri_don))
                }
            }
        } else {
            var sayfaMetni by rememberSaveable(kitap.id) {
                mutableStateOf(kitap.okunanSayfa.toString())
            }
            var sayfaHatali by rememberSaveable(kitap.id) {
                mutableStateOf(false)
            }

            val yuzde = if (kitap.sayfaSayisi > 0) {
                kitap.okunanSayfa * 100 / kitap.sayfaSayisi
            } else {
                0
            }

            val durumMesajiResId = when {
                kitap.okunanSayfa <= 0 -> R.string.durum_baslanmadi
                kitap.okunanSayfa >= kitap.sayfaSayisi -> R.string.durum_bitirildi
                yuzde >= 50 -> R.string.durum_yarisi_gecildi
                else -> R.string.durum_guzel_gidiyor
            }

            val kitapTamamlandi = kitap.okunanSayfa == kitap.sayfaSayisi

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(icBosluk)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    OutlinedButton(onClick = onGeri) {
                        Text(text = stringResource(R.string.geri_don))
                    }
                    Button(
                        onClick = {
                            val paylasMetni = context.getString(
                                R.string.paylas_metni,
                                kitap.ad,
                                kitap.yazar
                            )
                            val gonderIntent = Intent(Intent.ACTION_SEND)
                            gonderIntent.type = "text/plain"
                            gonderIntent.putExtra(Intent.EXTRA_TEXT, paylasMetni)
                            val secici = Intent.createChooser(
                                gonderIntent,
                                context.getString(R.string.paylas)
                            )
                            context.startActivity(secici)
                        }
                    ) {
                        Text(text = stringResource(R.string.paylas))
                    }
                }

                Text(
                    text = kitap.ad,
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    text = stringResource(R.string.yazar_degeri, kitap.yazar),
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = stringResource(R.string.tur_degeri, kitap.tur),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = stringResource(
                        R.string.sayfa_durumu,
                        kitap.okunanSayfa,
                        kitap.sayfaSayisi,
                        yuzde
                    ),
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = stringResource(durumMesajiResId),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.secondary
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = stringResource(R.string.okunan_sayfa_guncelle_baslik),
                    style = MaterialTheme.typography.titleSmall
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = sayfaMetni,
                        onValueChange = { yeniDeger ->
                            sayfaMetni = yeniDeger
                            sayfaHatali = false
                        },
                        isError = sayfaHatali,
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        label = { Text(text = stringResource(R.string.okunan_sayfa_etiket)) },
                        modifier = Modifier.weight(1f)
                    )
                    Button(
                        onClick = {
                            val girilenSayi = sayfaMetni.trim().toIntOrNull()
                            if (girilenSayi == null || girilenSayi < 0 || girilenSayi > kitap.sayfaSayisi) {
                                sayfaHatali = true
                            } else {
                                sayfaHatali = false
                                onSayfaGuncelle(girilenSayi)
                            }
                        }
                    ) {
                        Text(text = stringResource(R.string.guncelle))
                    }
                }

                if (sayfaHatali) {
                    Text(
                        text = stringResource(R.string.hatali_sayfa_araligi, kitap.sayfaSayisi),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = stringResource(R.string.puan_ver_baslik),
                    style = MaterialTheme.typography.titleSmall
                )

                PuanSecici(
                    seciliPuan = kitap.puan,
                    etkin = kitapTamamlandi,
                    onPuanSecildi = onPuanVer
                )

                Spacer(modifier = Modifier.weight(1f))

                Button(
                    onClick = onSil,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = stringResource(R.string.kitabi_sil))
                }
            }
        }
    }
}
