# Input data
golongan = input("Masukkan Golongan (A/B/C): ").upper()
jam_lembur = int(input("Masukkan Jam Lembur: "))

# Logika Gaji Pokok
if golongan == "A":
    gaji_pokok = 5000000
elif golongan == "B":
    gaji_pokok = 6500000
elif golongan == "C":
    gaji_pokok = 9500000
else:
    gaji_pokok = 0

# Logika Persentase Lembur
if jam_lembur == 1:
    persen = 0.30
elif jam_lembur == 2:
    persen = 0.32
elif jam_lembur == 3:
    persen = 0.34
elif jam_lembur == 4:
    persen = 0.36
elif jam_lembur >= 5:
    persen = 0.38
else:
    persen = 0

# Hitung Total
gaji_lembur = gaji_pokok * persen
total_penghasilan = gaji_pokok + gaji_lembur

print(f"Total Penghasilan: Rp {total_penghasilan:,.0f}")