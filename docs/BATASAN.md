# Batasan yang Diketahui

Catatan ini menampung batasan platform dan keputusan teknis yang disengaja, agar tidak
diam-diam dianggap bug.

## 60 fps dan kelancaran

- **Tidak ada motion interpolation sejati.** Optical flow atau model berbasis AI tidak
  realistis di Exynos 9825 / Helio G99 pada 1080p realtime dan akan melanggar target CPU,
  termal, dan zero-copy. Fitur ini ditolak, bukan ditunda.
- **Blend 60 hanya frame blending.** Saat aktif dan keluaran 60 fps, tick yang tidak
  mendapat frame sumber baru mengeluarkan campuran 50:50 dua frame asli terakhir. Gerakan
  terlihat lebih halus, tetapi ada bayangan ganda pada gerakan cepat dan teks. Jumlah
  frame encoder menjadi dua kali lipat, sehingga panas, bitrate, dan ukuran file naik.
  Default mati.
- **Upscale resolusi tidak disediakan.** 720p ke 1080p hanya menambah beban tanpa detail
  baru; 1080p sudah menjadi opsi keluaran.
- **Fps capture bergantung sumber.** UVC 60 fps hanya bila format 60 tersedia; bila
  firmware menolak, sumber jatuh ke 30 fps. Kamera lokal 60 fps hanya bila rentang AE
  perangkat mendukung. Rekam layar mengikuti refresh layar karena MediaProjection tidak
  menerima parameter fps. Bila 60 fps tidak tersedia, sumber tetap 30 fps dan keluaran
  60 fps berisi frame duplikat (atau campuran bila Blend 60 aktif).
- **Pratinjau tetap maksimal 30 fps** sesuai PRD 9.2 #5 untuk menghemat daya. Yang berjalan
  60 fps adalah rekaman dan siaran.
- **1080p60 bersifat bersyarat per perangkat.** Di Helio G99 hasil uji bisa memaksa 720p60
  atau 30 fps. Angka aktual dicatat di `docs/HASIL_UJI.md`.

## Konfigurasi saat merekam

- Yang bisa diubah tanpa menghentikan rekaman: fps 30/60 pada ukuran kanvas yang sama,
  preset dengan ukuran sama, bitrate, pratinjau (aktif/mati, hemat daya), Blend 60, ganti
  scene, tambah/hapus/geser/ubah sumber, serta seluruh kontrol audio.
- **Resolusi dan orientasi terkunci saat merekam.** Mengubahnya membutuhkan encoder dan
  track muxer baru; ini sengaja tidak dilakukan agar file rekaman dan siaran tidak terputus.
- **Perubahan fps saat merekam hanya mengubah laju keluaran**, bukan laju capture sumber.
  Sebagian encoder membatasi laju mengikuti nilai saat mulai; bila perangkat menunjukkannya,
  mulai rekaman langsung pada fps yang diinginkan. Untuk 60 fps asli, pilih 60 sebelum mulai
  merekam. Setelah itu sumber UVC/kamera dibuka ulang agar capture ikut 60.
- **Siaran memakai encoder yang sama dengan rekaman.** Tidak ada encoder kedua; 60 fps
  siaran menuntut uplink sekitar dua kali lipat dan tetap dibatasi bitrate preset serta
  bitrate adaptif.

## Web

- **Capture card 60 fps bergantung browser dan perangkat.** Web meminta `frameRate` ideal
  sesuai profil (maksimal 60). Ganti profil akan membuka ulang perangkat, dan mode yang
  tidak mengirim frame ditolak. Bila 1080p60 tidak tersedia, web mencoba 720p60, lalu
  kembali ke mode tanpa syarat fps (biasanya 30 fps) agar gambar tetap tampil.
- **Blend 60 di web memakai Canvas2D (CPU), bukan GPU zero-copy.** Untuk sumber 30 fps,
  tick duplikat mencampur dua frame terakhir. Biaya satu salinan dan satu gambar penuh per
  tick; 720p aman, 1080p60 bisa menurunkan fps di laptop kelas bawah. Default mati.
- **Resolusi, orientasi, dan bitrate terkunci saat merekam** karena `MediaRecorder` tidak
  bisa mengubah bitrate di tengah rekaman. Berbeda dari Android yang bisa mengubah bitrate
  dan fps tanpa menghentikan rekaman.
- **Web tidak menyiarkan RTMP.** Tanpa server relay, web hanya merekam lokal, proyektor
  multi-layar, dan chat. Siaran langsung tetap hanya di aplikasi Android.

## Lain-lain

- Audio internal ponsel bergantung izin aplikasi sumber (batasan Android 10+).
- Chat TikTok belum tersedia lewat jalur resmi.
