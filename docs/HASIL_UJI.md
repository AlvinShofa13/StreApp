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

## Web (rekam lokal di browser)

Status: **belum diuji di browser**.

| Perangkat | Profil | Fps sumber | Fps keluaran | Drop frame | CPU | Memori | Durasi | Catatan |
| --- | --- | --- | --- | --- | --- | --- | --- | --- |
| PC + capture card | 1080p60, game |  |  |  |  |  |  |  |
| PC + capture card | 720p60, game + kamera |  |  |  |  |  |  |  |

Yang perlu dicatat saat uji web:

1. Pilih profil 1080p60 atau 720p60, lalu tambahkan capture card. Cek `stats.actualFps`
   di overlay debug dan fps di `video.getVideoTracks()[0].getSettings().frameRate`.
2. Ulangi dengan capture card sudah terpasang lalu ganti profil 30 ke 60 dan sebaliknya:
   gambar harus muncul lagi dalam beberapa detik di mode yang didukung.
3. Catat baris `[StreApp] capture <lebar>x<tinggi> @ <fps> fps` dari console browser;
   baris ini menunjukkan mode nyata yang dipakai capture card.
3. Rekam game bergerak cepat: tanpa Blend 60 harus terlihat 60 fps nyata, bukan 30 ganda.
4. Nyalakan Blend 60 dengan sumber 30 fps: periksa ghosting dan penurunan fps.
5. Pastikan mode hemat pratinjau (15 fps) dimatikan saat merekam 60 fps.

## Hasil sebelumnya

Belum ada catatan pada berkas ini. Tambahkan hasil T1.1, T1.3, dan T4.3 bila sudah diukur.
