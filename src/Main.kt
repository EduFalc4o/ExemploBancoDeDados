import java.math.BigDecimal

fun main() {
    val instalacao : Servico = Servico(
        preco = "800,50".toBigDecimal(),
        Funcionario(
            1234567895,
            "João",
            20,
            "Macho",
            "Instalador",
            BigDecimal("200"),
            2,
            "Agilidade"//isso são classes alinhadas
        )
    )
}