# Program Perhitungan Rata-rata Nilai Siswa

## Deskripsi Program
Program ini menghitung rata-rata nilai dari sejumlah siswa. Program akan meminta input jumlah siswa, kemudian meminta nilai untuk setiap siswa, dan menghitung rata-ratanya.

## Cara Kerja Program

### Input
Program meminta pengguna memasukkan:
1. **Jumlah siswa** (integer)
2. **Nilai untuk setiap siswa** (integer) - sebanyak jumlah siswa

### Proses
1. Deklarasi variabel `temp` untuk menampung total nilai (dimulai dari 0)
2. Perulangan `for` sebanyak jumlah siswa:
   - Meminta input nilai ke-i
   - Menambahkan nilai tersebut ke variabel `temp`
3. Setelah semua nilai diinput, hitung rata-rata:
   - Rata-rata = total nilai / jumlah siswa

**Formula:**
```
Rata-rata = (Σ nilai) / jumlah siswa
```

### Output
Program menampilkan rata-rata nilai dari semua siswa.

## Cara Menjalankan
```bash
javac OneDay/Soal3point1.java
java OneDay.Soal3point1
```

## Screenshot Output

![Screenshot Soal3point1] ![alt text](<Screenshot 2025-11-03 151234.png>)

### Hasil Eksekusi Program:
```
Masukkan Jumlah Siswa : 
5
Masukkan nilai ke-1: 
90
Masukkan nilai ke-2: 
80
Masukkan nilai ke-3: 
85
Masukkan nilai ke-4: 
92
Masukkan nilai ke-5: 
98
Rata-rata nilai: 89
```

### Penjelasan Perhitungan:
```
Jumlah siswa: 5
Nilai-nilai:
- Siswa 1: 90
- Siswa 2: 80
- Siswa 3: 85
- Siswa 4: 92
- Siswa 5: 98

Total nilai: 90 + 80 + 85 + 92 + 98 = 445
Rata-rata: 445 / 5 = 89
```

## Contoh Output Lainnya

### Contoh 1 - 3 Siswa:
```
Masukkan Jumlah Siswa : 
3
Masukkan nilai ke-1: 
100
Masukkan nilai ke-2: 
85
Masukkan nilai ke-3: 
90
Rata-rata nilai: 91
```

### Contoh 2 - 4 Siswa:
```
Masukkan Jumlah Siswa : 
4
Masukkan nilai ke-1: 
75
Masukkan nilai ke-2: 
80
Masukkan nilai ke-3: 
85
Masukkan nilai ke-4: 
90
Rata-rata nilai: 82
```

## Catatan Teknis
- **Integer Division**: Program menggunakan pembagian integer (temp / jumlah)
- Hasil rata-rata akan dibulatkan ke bawah karena menggunakan tipe data integer
- Untuk hasil yang lebih presisi, bisa mengubah perhitungan menjadi `(double)temp / jumlah`

### Contoh Pembulatan Integer Division:
```
Total = 445, Jumlah = 5
445 / 5 = 89 (hasil integer, tidak ada desimal)

Total = 446, Jumlah = 5
446 / 5 = 89 (hasil sebenarnya 89.2, tapi dibulatkan ke 89)
```

## Improvement Suggestion
Untuk hasil lebih akurat, ubah baris perhitungan menjadi:
```java
System.out.println("Rata-rata nilai: " + ((double)temp / jumlah));
```
Hasilnya akan menampilkan desimal, contoh: 89.0 atau 89.2