# Hasil Uji Perangkat

Format laporan: perangkat, profil, fps sumber/keluaran, drop frame, CPU, suhu, memori,
durasi uji. Diisi dari pengujian fisik, bukan perkiraan.

## 60 fps dan konfigurasi realtime

Status: **belum diuji di perangkat**.

| Perangkat | Profil | Fps sumber | Fps keluaran | Drop frame | CPU | Suhu | Memori | Durasi | Catatan |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| Helio G99 | 720p60, UVC + kamera + mic |  |  |  |  |  |  |  |  |
| Helio G99 | 1080p60, UVC + kamera + mic |  |  |  |  |  |  |  |  |
| Exynos 9825 | 1080p60, UVC + kamera + mic |  |  |  |  |  |  |  |  |

Yang perlu dicatat saat uji:

1. Fps sumber di panel info UVC/kamera dan fps keluaran di `debug-overlay`.
2. Ganti 30 ke 60 saat merekam dan sebaliknya: rekaman tetap berjalan, tidak ada frame hitam.
3. Ganti preset dengan ukuran sama (Seimbang ke Tinggi) saat merekam.
4. Blend 60 aktif: periksa ghosting pada gerakan cepat dan kenaikan suhu.
5. Siaran 60 fps 10 menit sambil merekam lokal, tanpa encoder kedua.
6. Sesi 30 menit: CPU di bawah 40 persen, drop frame di bawah 1 persen, memori di bawah
   1,2 GB, tidak mencapai status termal severe.

## Hasil sebelumnya

Belum ada catatan pada berkas ini. Tambahkan hasil T1.1, T1.3, dan T4.3 bila sudah diukur.
