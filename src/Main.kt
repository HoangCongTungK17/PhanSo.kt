import kotlin.math.abs

private fun timUCLN(a: Int, b: Int): Int {
    var num1 = abs(a)
    var num2 = abs(b)
    while (num2 != 0) {
        val temp = num2
        num2 = num1 % num2
        num1 = temp
    }
    return num1
}

class PhanSo(var tuSo: Int, var mauSo: Int) : Comparable<PhanSo> {
    init {
        if (mauSo == 0) {
            throw IllegalArgumentException("khong hop le")
        }
        if (mauSo < 0) {
            tuSo = -tuSo
            mauSo = -mauSo
        }
    }
    fun nhap() {
        do {
            print("nhap tu so: ")
            val ts = readlnOrNull()?.toIntOrNull()
            print("nhap mau so: ")
            val ms = readlnOrNull()?.toIntOrNull()
            if (ts != null && ms != null && ts != 0 && ms != 0) {
                this.tuSo = ts
                this.mauSo = ms
                if (this.mauSo < 0) {
                    this.tuSo = -this.tuSo
                    this.mauSo = -this.mauSo
                }
                break
            } else {
                // tu hoac mau bang 0
                println("hay nhap lai")
            }
        } while (true)
    }

    override fun toString(): String {
        return "$tuSo/$mauSo"
    }

    fun toiGian() {
        val ucln = timUCLN(this.tuSo, this.mauSo)
        this.tuSo /= ucln
        this.mauSo /= ucln
    }

    fun tinhTong(other: PhanSo): PhanSo {
        val tuSoMoi = this.tuSo * other.mauSo + other.tuSo * this.mauSo
        val mauSoMoi = this.mauSo * other.mauSo
        val ketQua = PhanSo(tuSoMoi, mauSoMoi)
        ketQua.toiGian()
        return ketQua
    }

    override fun compareTo(other: PhanSo): Int {
        val giaTri1 = this.tuSo * other.mauSo
        val giaTri2 = other.tuSo * this.mauSo
        return giaTri1.compareTo(giaTri2) //trả về -1, 0, 1
    }
}

fun main() {
    // 1. nhap mang phan so
    print("nhap so luong phan so: ")
    val n = readln().toInt()
    val danhSachPhanSo = mutableListOf<PhanSo>()

    for (i in 1..n) {
        println("nhap phan so $i:")
        val ps = PhanSo(1, 1)
        ps.nhap()
        danhSachPhanSo.add(ps)
    }

    // 2. in ra mang phan so da nhap
    println("\n--- mang phan so da nhap ---")
    println(danhSachPhanSo.joinToString(", "))

    // 3. toi gian phan tu mang
    println("\n--- mang toi gian ---")
    danhSachPhanSo.forEach { it.toiGian() }
    println(danhSachPhanSo.joinToString(", "))

    // 4. tong cac phan so
    println("\n--- tong phan so---")
    if (danhSachPhanSo.isNotEmpty()) {
        val tong = danhSachPhanSo.reduce { acc, phanSo -> acc.tinhTong(phanSo) }
        println("tong phan so la: $tong")
    } else {
        println("mang khong co phan tu nao")
    }

    // 5. phan so lon nhat
    println("\n--- phan so lon nhat ---")
    val maxPhanSo = danhSachPhanSo.maxOrNull()
    if (maxPhanSo != null) {
        println("phan so lon nhat la: $maxPhanSo")
    } else {
        println("mang khong co phan tu nao")
    }

    // 6. sx giam dan
    println("\n--- mang sau khi sap xep giam dan---")
    danhSachPhanSo.sortByDescending { it }
    println(danhSachPhanSo.joinToString(", "))
}