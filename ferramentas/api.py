#!/usr/bin/env python3
"""A API do curso: arquivos JSON e imagens PNG, publicados pelo GitHub Pages a partir de docs/.

  docs/api/receitas.json          a lista, com o resumo das 12 receitas
  docs/api/receitas/<id>.json     uma receita completa, com ingredientes e preparo
  docs/api/imagens/<nome>.png     o desenho de cada prato

Uso:
  python3 ferramentas/api.py                    gera tudo (as imagens precisam do Pillow)
  python3 ferramentas/api.py --sem-imagens      gera só os JSON
  python3 ferramentas/api.py --base ENDERECO    usa outro endereço nos campos "imagem"

As receitas estão descritas uma vez só, aqui. Para mudar uma receita ou acrescentar outra,
altere a lista RECEITAS e rode o script de novo.
"""
from __future__ import annotations

import json
import sys
from pathlib import Path

import ilustracoes

RAIZ = Path(__file__).resolve().parent.parent
SAIDA = RAIZ / "docs" / "api"

# O endereço em que o GitHub Pages publica a pasta docs/api deste repositório.
BASE = "https://fsilva-alt.github.io/android-03/api"

RECEITAS = [
    {
        "nome": "Brigadeiro",
        "desenho": "brigadeiro",
        "categoria": "Doce",
        "minutos": 25,
        "porcoes": "30 unidades",
        "vegetariana": True,
        "dica": "Unte as mãos com manteiga na hora de enrolar.",
        "ingredientes": [
            "1 lata de leite condensado",
            "3 colheres (sopa) de chocolate em pó",
            "1 colher (sopa) de manteiga",
            "Chocolate granulado",
        ],
        "preparo": [
            "Leve ao fogo baixo o leite condensado, o chocolate e a manteiga.",
            "Mexa sem parar até soltar do fundo da panela.",
            "Deixe esfriar, enrole as bolinhas e passe no granulado.",
        ],
    },
    {
        "nome": "Pão de queijo",
        "desenho": "pao_de_queijo",
        "categoria": "Salgado",
        "minutos": 40,
        "porcoes": "25 unidades",
        "vegetariana": True,
        "dica": None,
        "ingredientes": [
            "500 g de polvilho azedo",
            "1 xícara de leite",
            "1/2 xícara de óleo",
            "2 ovos",
            "200 g de queijo meia cura ralado",
            "1 colher (chá) de sal",
        ],
        "preparo": [
            "Ferva o leite com o óleo e o sal e despeje sobre o polvilho.",
            "Espere amornar e misture os ovos e o queijo.",
            "Faça bolinhas e asse a 180 °C por 25 minutos.",
        ],
    },
    {
        "nome": "Bolo de cenoura",
        "desenho": "bolo_de_cenoura",
        "categoria": "Doce",
        "minutos": 50,
        "porcoes": "8 fatias",
        "vegetariana": True,
        "dica": "A cobertura é a receita 1, tirada do fogo antes de dar o ponto.",
        "ingredientes": [
            "3 cenouras médias",
            "3 ovos",
            "1 xícara de óleo",
            "2 xícaras de açúcar",
            "2 xícaras de farinha de trigo",
            "1 colher (sopa) de fermento em pó",
        ],
        "preparo": [
            "Bata no liquidificador as cenouras, os ovos e o óleo.",
            "Misture o açúcar, a farinha e, por último, o fermento.",
            "Asse a 180 °C por 40 minutos.",
        ],
    },
    {
        "nome": "Pudim de leite",
        "desenho": "pudim",
        "categoria": "Doce",
        "minutos": 90,
        "porcoes": "10 fatias",
        "vegetariana": True,
        "dica": "Desenforme só depois de bem gelado.",
        "ingredientes": [
            "1 xícara de açúcar, para a calda",
            "1 lata de leite condensado",
            "2 latas de leite (use a lata como medida)",
            "3 ovos",
        ],
        "preparo": [
            "Derreta o açúcar na fôrma até virar caramelo.",
            "Bata no liquidificador o leite condensado, o leite e os ovos e despeje na fôrma.",
            "Asse em banho-maria a 180 °C por 1 hora e desenforme gelado.",
        ],
    },
    {
        "nome": "Coxinha",
        "desenho": "coxinha",
        "categoria": "Salgado",
        "minutos": 90,
        "porcoes": "30 unidades",
        "vegetariana": False,
        "dica": None,
        "ingredientes": [
            "500 g de peito de frango cozido e desfiado",
            "2 xícaras do caldo do frango",
            "2 xícaras de farinha de trigo",
            "1 colher (sopa) de manteiga",
            "1 ovo e farinha de rosca, para empanar",
            "Óleo, para fritar",
        ],
        "preparo": [
            "Ferva o caldo com a manteiga, junte a farinha de uma vez e mexa até soltar da panela.",
            "Abra a massa na mão, recheie com o frango e modele a coxinha.",
            "Passe no ovo e na farinha de rosca e frite em óleo quente.",
        ],
    },
    {
        "nome": "Açaí na tigela",
        "desenho": "acai",
        "categoria": "Doce",
        "minutos": 10,
        "porcoes": "2 tigelas",
        "vegetariana": True,
        "dica": None,
        "ingredientes": [
            "400 g de polpa de açaí congelada",
            "1 banana",
            "2 colheres (sopa) de xarope de guaraná",
            "Granola e frutas, para servir",
        ],
        "preparo": [
            "Bata no liquidificador a polpa, a banana e o xarope até ficar cremoso.",
            "Sirva na tigela.",
            "Cubra com granola e frutas.",
        ],
    },
    {
        "nome": "Beijinho",
        "desenho": "beijinho",
        "categoria": "Doce",
        "minutos": 25,
        "porcoes": "30 unidades",
        "vegetariana": True,
        "dica": "O cravo é enfeite: avise quem for comer.",
        "ingredientes": [
            "1 lata de leite condensado",
            "1 colher (sopa) de manteiga",
            "100 g de coco ralado",
            "Açúcar cristal e cravos-da-índia, para decorar",
        ],
        "preparo": [
            "Leve ao fogo baixo o leite condensado, a manteiga e metade do coco.",
            "Mexa sem parar até soltar do fundo da panela.",
            "Deixe esfriar, enrole as bolinhas, passe no açúcar e no resto do coco e espete um cravo em cada uma.",
        ],
    },
    {
        "nome": "Quindim",
        "desenho": "quindim",
        "categoria": "Doce",
        "minutos": 60,
        "porcoes": "12 unidades",
        "vegetariana": True,
        "dica": None,
        "ingredientes": [
            "10 gemas",
            "1 xícara de açúcar",
            "100 g de coco ralado",
            "1 colher (sopa) de manteiga derretida",
        ],
        "preparo": [
            "Misture as gemas peneiradas, o açúcar, o coco e a manteiga.",
            "Distribua em forminhas untadas com manteiga e açúcar.",
            "Asse em banho-maria a 180 °C por 40 minutos e desenforme morno.",
        ],
    },
    {
        "nome": "Bolo de fubá",
        "desenho": "bolo_de_fuba",
        "categoria": "Doce",
        "minutos": 50,
        "porcoes": "10 fatias",
        "vegetariana": True,
        "dica": "Fica melhor com café passado na hora.",
        "ingredientes": [
            "3 ovos",
            "2 xícaras de açúcar",
            "1 xícara de óleo",
            "1 xícara de leite",
            "2 xícaras de fubá",
            "1 xícara de farinha de trigo",
            "1 colher (sopa) de fermento em pó",
        ],
        "preparo": [
            "Bata no liquidificador os ovos, o açúcar, o óleo e o leite.",
            "Misture o fubá, a farinha e, por último, o fermento.",
            "Asse a 180 °C por 40 minutos.",
        ],
    },
    {
        "nome": "Tapioca",
        "desenho": "tapioca",
        "categoria": "Salgado",
        "minutos": 15,
        "porcoes": "2 unidades",
        "vegetariana": True,
        "dica": "A frigideira não leva óleo.",
        "ingredientes": [
            "1 xícara de goma de tapioca hidratada",
            "100 g de queijo coalho ralado",
            "1 pitada de sal",
        ],
        "preparo": [
            "Peneire metade da goma sobre a frigideira quente, cobrindo o fundo.",
            "Quando a goma grudar e virar um disco, espalhe o queijo.",
            "Dobre ao meio e sirva quente.",
        ],
    },
    {
        "nome": "Pastel",
        "desenho": "pastel",
        "categoria": "Salgado",
        "minutos": 40,
        "porcoes": "10 unidades",
        "vegetariana": False,
        "dica": None,
        "ingredientes": [
            "500 g de massa de pastel",
            "300 g de carne moída refogada",
            "1 ovo cozido picado",
            "Azeitonas picadas",
            "Óleo, para fritar",
        ],
        "preparo": [
            "Corte a massa em retângulos e ponha o recheio frio no meio.",
            "Dobre e aperte as bordas com um garfo.",
            "Frite em óleo quente até dourar dos dois lados.",
        ],
    },
    {
        "nome": "Romeu e Julieta",
        "desenho": "romeu_e_julieta",
        "categoria": "Doce",
        "minutos": 5,
        "porcoes": "4 porções",
        "vegetariana": True,
        "dica": "Com o queijo quente, passado na chapa, vira outra sobremesa.",
        "ingredientes": [
            "200 g de queijo minas",
            "200 g de goiabada cascão",
        ],
        "preparo": [
            "Corte o queijo e a goiabada em fatias da mesma espessura.",
            "Ponha uma fatia de goiabada sobre cada fatia de queijo.",
            "Sirva na hora.",
        ],
    },
]


def arquivo_da_imagem(receita: dict) -> str:
    return receita["desenho"].replace("_", "-") + ".png"


def completa(numero: int, receita: dict, base: str) -> dict:
    """A receita como a API a entrega em receitas/<id>.json."""
    return {
        "id": numero,
        "nome": receita["nome"],
        "categoria": receita["categoria"],
        "minutos": receita["minutos"],
        "porcoes": receita["porcoes"],
        "vegetariana": receita["vegetariana"],
        "imagem": f"{base}/imagens/{arquivo_da_imagem(receita)}",
        "dica": receita["dica"],
        "ingredientes": receita["ingredientes"],
        "preparo": receita["preparo"],
    }


def resumo(completa_: dict) -> dict:
    """O que entra na lista: tudo, menos a dica, os ingredientes e o preparo."""
    return {k: v for k, v in completa_.items() if k not in ("dica", "ingredientes", "preparo")}


def escreve_json(caminho: Path, dados) -> None:
    caminho.parent.mkdir(parents=True, exist_ok=True)
    texto = json.dumps(dados, ensure_ascii=False, indent=2) + "\n"
    caminho.write_text(texto, encoding="utf-8", newline="\n")


def main() -> None:
    argumentos = sys.argv[1:]
    base = BASE
    if "--base" in argumentos:
        base = argumentos[argumentos.index("--base") + 1].rstrip("/")

    completas = [completa(i, r, base) for i, r in enumerate(RECEITAS, start=1)]
    escreve_json(SAIDA / "receitas.json", [resumo(c) for c in completas])
    for c in completas:
        escreve_json(SAIDA / "receitas" / f"{c['id']}.json", c)
    print(f"{len(completas)} receitas em {SAIDA.relative_to(RAIZ)}/ (imagens em {base}/imagens/)")

    if "--sem-imagens" in argumentos:
        return
    try:
        import PIL  # noqa: F401
    except ImportError:
        print("Sem o Pillow, as imagens não foram geradas. Instale com: pip install pillow")
        return
    (SAIDA / "imagens").mkdir(parents=True, exist_ok=True)
    for receita in RECEITAS:
        formas = ilustracoes.DESENHOS[receita["desenho"]]()
        ilustracoes.para_png(formas).save(SAIDA / "imagens" / arquivo_da_imagem(receita), optimize=True)
    print(f"{len(RECEITAS)} imagens em {(SAIDA / 'imagens').relative_to(RAIZ)}/")


if __name__ == "__main__":
    main()
