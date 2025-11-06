function carregaPagina() {
    let loginErro = document.getElementById('loginInvalido');

    $(loginErro).html('');
}

$(document).ready(function () {
    $("#Senha").blur(function validaSenha() {
        let senha = document.getElementById('Senha');
        let loginErro = document.getElementById('loginInvalido');

        if (senha.value == "12345") {
            $(loginErro).html('Senha Fraca');
            return false;
        } else if (senha.value == "") {
            $(loginErro).html('Insira uma Senha');
            return false;
        } else {
            $(loginErro).html('Senha Forte');
            return false;
        }
    });
});

$(document).ready(function () {
    $("#btnLogin").click(function validacao() {
        let email = document.getElementById('Email');
        let loginErro = document.getElementById('loginInvalido');

        if (email.value == "") {
            $(loginErro).html('Insira um Email');
            return false;
        }

        if (senha.value == "") {
            $(loginErro).html('Insira uma Senha');
            return false;
        }
    });
});

$(document).ready(function () {
    $("#btnCadastrar").click(function salvar() {
        alert('Usuário Cadastrado com Sucesso')
    });
});