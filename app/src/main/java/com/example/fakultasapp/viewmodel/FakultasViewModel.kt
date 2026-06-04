package com.example.fakultasapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fakultasapp.R
import com.example.fakultasapp.model.Fakultas
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FakultasViewModel : ViewModel() {

    // ── Daftar Fakultas ──────────────────────────────────────────
    private val _fakultasList = MutableStateFlow<List<Fakultas>>(emptyList())
    val fakultasList: StateFlow<List<Fakultas>> = _fakultasList

    private val _isLoadingList = MutableStateFlow(false)
    val isLoadingList: StateFlow<Boolean> = _isLoadingList

    // ── Detail Fakultas ──────────────────────────────────────────
    private val _selectedFakultas = MutableStateFlow<Fakultas?>(null)
    val selectedFakultas: StateFlow<Fakultas?> = _selectedFakultas

    private val _isLoadingDetail = MutableStateFlow(false)
    val isLoadingDetail: StateFlow<Boolean> = _isLoadingDetail

    // ── Data statis 15 Fakultas Universitas Andalas ──────────────
    // Nama file gambar: taruh di res/drawable dengan nama sesuai gambarResId
    // Contoh: fakultas_hukum.png, fakultas_teknik.png, dst.
    private val allFakultas = listOf(
        Fakultas(
            id = 1,
            nama = "Fakultas Hukum",
            deskripsi = "Fakultas Hukum Universitas Andalas menghasilkan sarjana " +
                    "hukum yang berintegritas, berpengetahuan luas, dan mampu " +
                    "berkontribusi dalam penegakan hukum di Indonesia.",
            jumlahProdi = 1,
            namaProdi = listOf("Ilmu Hukum"),
            gambarResId = R.drawable.fakultas_hukum
        ),
        Fakultas(
            id = 2,
            nama = "Fakultas Pertanian",
            deskripsi = "Fakultas Pertanian Universitas Andalas adalah salah satu " +
                    "fakultas tertua yang fokus pada pengembangan ilmu pertanian " +
                    "tropika dan ketahanan pangan nasional.",
            jumlahProdi = 7,
            namaProdi = listOf(
                "Agroteknologi",
                "Agribisnis",
                "Ilmu Tanah",
                "Proteksi Tanaman",
                "Kehutanan",
                "Agroekotekonologi",
                "Penyuluhan Pertanian"
            ),
            gambarResId = R.drawable.fakultas_pertanian
        ),
        Fakultas(
            id = 3,
            nama = "Fakultas Kedokteran",
            deskripsi = "Fakultas Kedokteran Universitas Andalas mendidik calon " +
                    "dokter dan tenaga kesehatan yang profesional, beretika, " +
                    "dan berdedikasi melayani masyarakat luas.",
            jumlahProdi = 3,
            namaProdi = listOf(
                "Pendidikan Dokter",
                "Psikologi",
                "Kebidanan"
            ),
            gambarResId = R.drawable.fakultas_kedokteran
        ),
        Fakultas(
            id = 4,
            nama = "Fakultas MIPA",
            deskripsi = "Fakultas Matematika dan Ilmu Pengetahuan Alam Universitas " +
                    "Andalas menyelenggarakan pendidikan sains dasar berkualitas " +
                    "tinggi yang berorientasi riset dan inovasi.",
            jumlahProdi = 5,
            namaProdi = listOf(
                "Matematika",
                "Fisika",
                "Kimia",
                "Biologi",
                "Statistika dan Sains Data"
            ),
            gambarResId = R.drawable.fakultas_mipa
        ),
        Fakultas(
            id = 5,
            nama = "Fakultas Peternakan",
            deskripsi = "Fakultas Peternakan Universitas Andalas fokus pada " +
                    "pengembangan ilmu peternakan tropika dan produksi ternak " +
                    "berkelanjutan untuk mendukung ketahanan pangan nasional.",
            jumlahProdi = 1,
            namaProdi = listOf("Ilmu Peternakan"),
            gambarResId = R.drawable.fakultas_peternakan
        ),
        Fakultas(
            id = 6,
            nama = "Fakultas Teknik",
            deskripsi = "Fakultas Teknik Universitas Andalas menghasilkan lulusan " +
                    "kompeten di bidang rekayasa dan teknologi yang siap bersaing " +
                    "di tingkat nasional maupun internasional.",
            jumlahProdi = 6,
            namaProdi = listOf(
                "Teknik Sipil",
                "Teknik Mesin",
                "Teknik Industri",
                "Teknik Lingkungan",
                "Teknik Elektro",
                "Arsitektur"
            ),
            gambarResId = R.drawable.fakultas_teknik
        ),
        Fakultas(
            id = 7,
            nama = "Fakultas Ekonomi dan Bisnis",
            deskripsi = "Fakultas Ekonomi Bisnis Universitas Andalas berfokus pada " +
                    "pengembangan ilmu ekonomi, manajemen, dan akuntansi yang " +
                    "relevan dengan kebutuhan dunia bisnis modern.",
            jumlahProdi = 8,
            namaProdi = listOf(
                "Manajemen",
                "Akuntansi",
                "Ekonomi Pembangunan",
                "Akuntansi",
                "Administarasi Perkantoran",
                "Ilmu Ekonomi",
                "Manajemen Pemasaran",
                "Keuangan dan Perbankan"
            ),
            gambarResId = R.drawable.fakultas_ekonomi
        ),
        Fakultas(
            id = 8,
            nama = "Fakultas ISIP",
            deskripsi = "Fakultas Ilmu Sosial dan Ilmu Politik Universitas Andalas " +
                    "mengkaji fenomena sosial, politik, dan komunikasi untuk " +
                    "melahirkan analis kebijakan yang handal.",
            jumlahProdi = 6,
            namaProdi = listOf(
                "Ilmu Komunikasi",
                "Hubungan Internasional",
                "Administrasi Publik",
                "Sosiologi",
                "Ilmu Politik",
                "Antropologi Sosial"
            ),
            gambarResId = R.drawable.fakultas_isip
        ),
        Fakultas(
            id = 9,
            nama = "Fakultas Farmasi",
            deskripsi = "Fakultas Farmasi Universitas Andalas mendidik apoteker " +
                    "profesional dan peneliti farmasi yang unggul dalam " +
                    "pengembangan obat dan pelayanan kesehatan masyarakat.",
            jumlahProdi = 1,
            namaProdi = listOf("Farmasi"),
            gambarResId = R.drawable.fakultas_farmasi
        ),
        Fakultas(
            id = 10,
            nama = "Fakultas Teknologi Pertanian",
            deskripsi = "Fakultas Teknologi Pertanian Universitas Andalas mengkaji " +
                    "teknologi pengolahan hasil pertanian dan rekayasa pangan " +
                    "untuk meningkatkan nilai tambah produk pertanian lokal.",
            jumlahProdi = 2,
            namaProdi = listOf(
                "Teknologi Hasil Pertanian",
                "Teknik Pertanian dan Biosistem"
            ),
            gambarResId = R.drawable.fakultas_fateta
        ),
        Fakultas(
            id = 11,
            nama = "Fakultas Ilmu Budaya",
            deskripsi = "Fakultas Ilmu Budaya Universitas Andalas melestarikan dan " +
                    "mengembangkan kebudayaan melalui kajian sastra, sejarah, " +
                    "dan seni sebagai wadah eksplorasi kreativitas.",
            jumlahProdi = 5,
            namaProdi = listOf(
                "Sastra Indonesia",
                "Sastra Inggris",
                "Sastra Jepang",
                "Sastra Minangkabau",
                "Ilmu Sejarah"
            ),
            gambarResId = R.drawable.fakultas_ilmu_budaya
        ),
        Fakultas(
            id = 12,
            nama = "Fakultas Kesehatan Masyarakat",
            deskripsi = "Fakultas Kesehatan Masyarakat Universitas Andalas mengkaji " +
                    "kesehatan komunitas dan kebijakan kesehatan untuk meningkatkan " +
                    "derajat kesehatan masyarakat Indonesia.",
            jumlahProdi = 2,
            namaProdi = listOf(
                "Kesehatan Masyarakat",
                "Gizi"
            ),
            gambarResId = R.drawable.fakultas_fkm
        ),
        Fakultas(
            id = 13,
            nama = "Fakultas Keperawatan",
            deskripsi = "Fakultas Keperawatan Universitas Andalas mendidik perawat " +
                    "profesional yang kompeten dan berdedikasi dalam memberikan " +
                    "pelayanan keperawatan berkualitas kepada masyarakat.",
            jumlahProdi = 1,
            namaProdi = listOf("Ilmu Keperawatan"),
            gambarResId = R.drawable.fakultas_keperawatan
        ),
        Fakultas(
            id = 14,
            nama = "Fakultas Kedokteran Gigi",
            deskripsi = "Fakultas Kedokteran Gigi Universitas Andalas menghasilkan " +
                    "dokter gigi yang profesional, terampil, dan beretika dalam " +
                    "memberikan pelayanan kesehatan gigi dan mulut.",
            jumlahProdi = 1,
            namaProdi = listOf("Pendidikan Dokter Gigi"),
            gambarResId = R.drawable.fakultas_fkg
        ),
        Fakultas(
            id = 15,
            nama = "Fakultas Teknologi Informasi",
            deskripsi = "Fakultas Teknologi Informasi Universitas Andalas menghasilkan " +
                    "lulusan di bidang informatika, sistem informasi, dan teknik " +
                    "komputer yang siap menghadapi tantangan era digital.",
            jumlahProdi = 3,
            namaProdi = listOf(
                "Sistem Informasi",
                "Teknik Komputer",
                "Informatika"
            ),
            gambarResId = R.drawable.fakultas_fti
        )
    )

    // ── Fungsi publik ─────────────────────────────────────────────
    fun loadFakultasList() {
        viewModelScope.launch {
            _isLoadingList.value = true
            delay(1500) // Simulasi loading
            _fakultasList.value = allFakultas
            _isLoadingList.value = false
        }
    }

    fun loadFakultasDetail(fakultasId: Int) {
        viewModelScope.launch {
            _isLoadingDetail.value = true
            _selectedFakultas.value = null
            delay(1000) // Simulasi loading detail
            _selectedFakultas.value = allFakultas.find { it.id == fakultasId }
            _isLoadingDetail.value = false
        }
    }
}