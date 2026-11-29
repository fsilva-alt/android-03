#!/usr/bin/env python3
"""Ilustrações do curso: cada desenho é descrito uma vez e sai em dois formatos.

  assets/pratos/<nome>.svg           usado nas páginas do curso
  assets/pratos/android/<nome>.xml   VectorDrawable, copiado para res/drawable dos apps

Uso:
  python3 ferramentas/ilustracoes.py           gera os arquivos em assets/pratos/
  python3 ferramentas/ilustracoes.py --apps    também atualiza as cópias que já existem em
                                           exercicios/ e solucoes/ (res/drawable/<nome>.xml)

Os dois formatos usam só caminhos (path) com os mesmos dados, por isso ficam idênticos.
Tela de 200 x 200; cada desenho fica dentro de um círculo de cor suave.

Os pratos também saem em PNG, para a API do curso: quem gera é ferramentas/api.py,
com a função para_png() daqui (precisa do Pillow: pip install pillow).
"""
from __future__ import annotations

import math
import re
import sys
from pathlib import Path

RAIZ = Path(__file__).resolve().parent.parent
SAIDA = RAIZ / "assets" / "pratos"


# --- formas -------------------------------------------------------------------
def n(v: float) -> str:
    return f"{v:.2f}".rstrip("0").rstrip(".")


def circulo(cx, cy, r):
    return elipse(cx, cy, r, r)


def elipse(cx, cy, rx, ry):
    return (f"M{n(cx - rx)},{n(cy)} a{n(rx)},{n(ry)} 0 1,0 {n(2 * rx)},0 "
            f"a{n(rx)},{n(ry)} 0 1,0 {n(-2 * rx)},0 Z")


def retangulo(x, y, w, h, r=0):
    if r == 0:
        return f"M{n(x)},{n(y)} h{n(w)} v{n(h)} h{n(-w)} Z"
    return (f"M{n(x + r)},{n(y)} h{n(w - 2 * r)} a{n(r)},{n(r)} 0 0,1 {n(r)},{n(r)} "
            f"v{n(h - 2 * r)} a{n(r)},{n(r)} 0 0,1 {n(-r)},{n(r)} h{n(-(w - 2 * r))} "
            f"a{n(r)},{n(r)} 0 0,1 {n(-r)},{n(-r)} v{n(-(h - 2 * r))} "
            f"a{n(r)},{n(r)} 0 0,1 {n(r)},{n(-r)} Z")


def linha(x1, y1, x2, y2):
    return f"M{n(x1)},{n(y1)} L{n(x2)},{n(y2)}"


def cheio(d, cor, alfa=1.0):
    return {"d": d, "fill": cor, "alfa": alfa}


def traco(d, cor, largura, alfa=1.0):
    return {"d": d, "stroke": cor, "largura": largura, "alfa": alfa}


def fundo(cor):
    return cheio(circulo(100, 100, 96), cor)


def sombra(cx, cy, rx, ry=7):
    return cheio(elipse(cx, cy, rx, ry), "#000000", 0.13)


# --- cores --------------------------------------------------------------------
CHOCOLATE = "#5A3220"
CHOCOLATE_ESCURO = "#3F2114"
CHOCOLATE_CLARO = "#7A4A32"
BRANCO = "#FFFFFF"


def bola_de_chocolate(cx, cy, r):
    return [
        cheio(circulo(cx, cy, r), CHOCOLATE_ESCURO),
        cheio(circulo(cx - r * 0.06, cy - r * 0.08, r * 0.92), CHOCOLATE),
        cheio(elipse(cx - r * 0.36, cy - r * 0.42, r * 0.26, r * 0.15), BRANCO, 0.2),
    ]


def granulado(pontos):
    cores = ["#8A5A3C", "#2E170D", "#B07A52"]
    formas = []
    for i, (x, y, dx, dy) in enumerate(pontos):
        formas.append(traco(linha(x, y, x + dx, y + dy), cores[i % 3], 4.2))
    return formas


# --- pratos -------------------------------------------------------------------
def brigadeiro():
    f = [fundo("#F9D9C5"), sombra(100, 163, 50)]
    f += bola_de_chocolate(100, 92, 46)
    f += granulado([
        (72, 70, 7, -4), (90, 58, 8, 2), (112, 60, 6, 5), (128, 74, 7, -3),
        (62, 90, 6, 6), (82, 84, 8, -2), (102, 78, 2, 8), (120, 90, 8, 1),
        (138, 96, -4, 7), (70, 108, 8, 2), (92, 102, 6, -6), (112, 106, 7, 4),
        (130, 112, -7, 3), (98, 66, -7, 3),
    ])
    # forminha de papel, na frente da bola
    f.append(cheio("M48,116 Q100,136 152,116 L139,158 Q100,168 61,158 Z", "#FFF4E2"))
    f.append(cheio("M48,116 Q100,136 152,116 L150,123 Q100,143 50,123 Z", "#EAD3B0"))
    for x_topo, x_base in [(66, 73), (83, 87), (100, 100), (117, 113), (134, 127)]:
        f.append(traco(linha(x_topo, 131, x_base, 159), "#E3C9A2", 2.4))
    return f


def pao_de_queijo():
    f = [fundo("#D3EBD9"), sombra(100, 162, 62)]

    def pao(cx, cy, r):
        return [
            cheio(circulo(cx, cy, r), "#D9A441"),
            cheio(circulo(cx - 2, cy - 3, r - 3), "#F1C562"),
            cheio(elipse(cx - r * 0.3, cy - r * 0.42, r * 0.34, r * 0.2), "#FBE3A0"),
            cheio(elipse(cx + r * 0.3, cy + r * 0.12, r * 0.14, r * 0.09), "#DDA744"),
            cheio(elipse(cx - r * 0.12, cy + r * 0.42, r * 0.12, r * 0.07), "#DDA744"),
            cheio(elipse(cx + r * 0.42, cy - r * 0.32, r * 0.09, r * 0.06), "#DDA744"),
        ]

    f += pao(100, 78, 33)
    f += pao(70, 124, 35)
    f += pao(132, 124, 35)
    return f


def bolo_de_cenoura():
    f = [fundo("#D7E5F8"), sombra(100, 160, 66)]
    f.append(cheio(elipse(100, 154, 70, 10), BRANCO))
    # massa
    f.append(cheio(retangulo(52, 82, 96, 68, 8), "#F29A36"))
    f.append(cheio(retangulo(52, 136, 96, 14, 7), "#DE8324"))
    for x, y, r in [(70, 108, 3.2), (92, 122, 2.6), (116, 106, 3), (132, 126, 2.6),
                    (104, 132, 2.2), (78, 130, 2.4), (126, 112, 2)]:
        f.append(cheio(circulo(x, y, r), "#F9BE6C"))
    # cobertura de chocolate, com gotas escorrendo
    f.append(cheio(
        "M46,84 Q46,62 68,62 L132,62 Q154,62 154,84 L154,92 Q154,100 147,100 "
        "Q140,100 140,92 Q140,88 134,88 Q128,88 128,96 L128,108 Q128,116 121,116 "
        "Q114,116 114,108 L114,94 Q114,88 107,88 Q100,88 100,94 L100,98 Q100,105 93,105 "
        "Q86,105 86,98 L86,94 Q86,88 79,88 Q72,88 72,96 L72,112 Q72,120 65,120 "
        "Q58,120 58,112 L58,96 Q58,92 52,92 Q46,92 46,84 Z", CHOCOLATE))
    f.append(traco("M64,72 Q100,66 136,72", CHOCOLATE_CLARO, 5))
    return f


def pudim():
    f = [fundo("#F6DCE8"), sombra(100, 166, 72)]
    f.append(cheio(elipse(100, 156, 80, 12), BRANCO))
    f.append(cheio(elipse(100, 153, 66, 9), "#C2681E"))
    # corpo
    f.append(cheio("M50,152 L68,80 Q70,68 82,68 L118,68 Q130,68 132,80 L150,152 "
                   "Q100,164 50,152 Z", "#F3C263"))
    f.append(cheio("M114,68 L118,68 Q130,68 132,80 L150,152 Q140,155 128,156 Z", "#E2AA48"))
    # calda
    f.append(cheio("M65,90 L68,80 Q70,66 82,66 L118,66 Q130,66 132,80 L136,98 "
                   "Q136,107 129,107 Q122,107 121,98 Q120,89 113,89 Q106,89 106,98 "
                   "L106,106 Q106,114 99,114 Q92,114 92,106 L92,96 Q92,89 85,89 "
                   "Q78,89 77,97 Q76,105 70,105 Q63,105 65,90 Z", "#A4511A"))
    f.append(traco("M82,74 Q100,70 118,74", "#C97A3A", 3.6))
    return f


def coxinha():
    f = [fundo("#E0ECC0"), sombra(100, 166, 50)]
    corpo = ("M100,36 C110,60 150,94 150,124 C150,150 128,164 100,164 "
             "C72,164 50,150 50,124 C50,94 90,60 100,36 Z")
    f.append(cheio(corpo, "#C57B2C"))
    f.append(cheio("M99,44 C107,66 142,96 142,122 C142,144 123,156 99,156 "
                   "C76,156 57,144 57,122 C57,96 91,66 99,44 Z", "#DC9440"))
    f.append(cheio(elipse(82, 104, 9, 20), "#EFB465", 0.75))
    for x, y, r, cor in [
        (104, 76, 2.2, "#B36A22"), (88, 126, 2.4, "#B36A22"), (118, 104, 2.6, "#B36A22"),
        (126, 132, 2.2, "#B36A22"), (100, 144, 2.4, "#B36A22"), (72, 138, 2, "#B36A22"),
        (110, 124, 2, "#F4C784"), (96, 100, 2, "#F4C784"), (130, 116, 1.8, "#F4C784"),
        (84, 146, 1.8, "#F4C784"), (114, 146, 2, "#F4C784"), (108, 92, 1.8, "#F4C784"),
    ]:
        f.append(cheio(circulo(x, y, r), cor))
    return f


def acai():
    f = [fundo("#FFE7B0"), sombra(100, 166, 56)]
    # tigela
    f.append(cheio(retangulo(80, 150, 40, 12, 4), "#D8CBB8"))
    f.append(cheio("M38,96 L162,96 A62,60 0 0,1 38,96 Z", "#F6EFE4"))
    f.append(cheio("M122,152 A62,60 0 0,0 162,96 L148,96 A50,54 0 0,1 112,154 Z", "#E3D7C5"))
    # açaí
    f.append(cheio(elipse(100, 96, 62, 17), "#F6EFE4"))
    f.append(cheio(elipse(100, 96, 56, 13.5), "#4A1C5C"))
    f.append(cheio(elipse(100, 94, 50, 10), "#63287A"))
    # banana
    for x, y in [(74, 92), (96, 87), (88, 100)]:
        f.append(cheio(elipse(x, y, 11, 5.5), "#F0CC62"))
        f.append(cheio(elipse(x, y - 0.6, 9.4, 4.3), "#FBE591"))
        f.append(cheio(elipse(x, y - 0.6, 2.2, 1.1), "#E2BD52"))
    # morango
    for x, y in [(122, 90), (136, 97)]:
        f.append(cheio(elipse(x, y, 8, 5), "#D7373F"))
        f.append(cheio(elipse(x - 1, y - 0.8, 4.4, 2.4), "#F0848A"))
    # granola
    for x, y in [(110, 100), (118, 103), (104, 104), (126, 101), (62, 98), (114, 95)]:
        f.append(cheio(elipse(x, y, 2.6, 1.6), "#D09A58"))
    return f


def beijinho():
    f = [fundo("#E7DDF4"), sombra(100, 163, 50)]
    f.append(cheio(circulo(100, 92, 46), "#E3D2A8"))
    f.append(cheio(circulo(97.2, 88.3, 42.3), "#FBF3DC"))
    f.append(cheio(elipse(83.4, 72.7, 12, 7), BRANCO, 0.6))
    # coco ralado
    cores = [BRANCO, "#E3D2A8", "#FFFDF4"]
    for i, (x, y, dx, dy) in enumerate([
        (70, 74, 7, -3), (88, 66, 7, 3), (112, 68, 6, 4), (126, 78, 6, -4),
        (62, 92, 6, 5), (80, 88, 7, -3), (104, 84, 3, 7), (120, 94, 7, 2),
        (136, 98, -4, 6), (72, 108, 7, 3), (92, 104, 6, -5), (112, 108, 6, 4),
        (128, 112, -6, 3),
    ]):
        f.append(traco(linha(x, y, x + dx, y + dy), cores[i % 3], 3.6))
    # cravo-da-índia, no topo
    for dx, dy in [(-6, -4), (6, -4), (0, -8)]:
        f.append(traco(linha(100, 56, 100 + dx, 56 + dy), "#6B3F22", 3))
    f.append(cheio(circulo(100, 57, 5.5), "#6B3F22"))
    f.append(cheio(circulo(99.2, 56, 2.4), "#8A5A3C"))
    # forminha de papel, na frente da bola
    f.append(cheio("M48,116 Q100,136 152,116 L139,158 Q100,168 61,158 Z", "#FFF4E2"))
    f.append(cheio("M48,116 Q100,136 152,116 L150,123 Q100,143 50,123 Z", "#EAD3B0"))
    for x_topo, x_base in [(66, 73), (83, 87), (100, 100), (117, 113), (134, 127)]:
        f.append(traco(linha(x_topo, 131, x_base, 159), "#E3C9A2", 2.4))
    return f


def quindim():
    f = [fundo("#CDE9EA"), sombra(100, 164, 70)]
    f.append(cheio(elipse(100, 154, 78, 12), BRANCO))
    # base de coco
    f.append(cheio("M48,128 L152,128 L156,144 Q100,160 44,144 Z", "#F6D774"))
    f.append(cheio("M44,144 Q100,160 156,144 L155,149 Q100,164 45,149 Z", "#E3BC4E"))
    # a parte de gema, brilhante
    f.append(cheio("M48,130 C50,74 150,74 152,130 Q100,142 48,130 Z", "#EE9E0C"))
    f.append(cheio("M56,126 C60,84 140,84 144,126 Q100,136 56,126 Z", "#F8BC25"))
    f.append(cheio(elipse(80, 102, 15, 7), BRANCO, 0.5))
    f.append(cheio(elipse(101, 93, 5, 2.6), BRANCO, 0.55))
    return f


def bolo_de_fuba():
    f = [fundo("#F7DCD2"), sombra(100, 162, 72)]
    f.append(cheio(elipse(100, 152, 80, 12), BRANCO))
    # lateral e topo do bolo, assado em fôrma de furo no meio
    f.append(cheio("M34,108 L34,128 Q34,152 100,152 Q166,152 166,128 L166,108 Z", "#D9982B"))
    f.append(cheio("M128,150 Q166,146 166,128 L166,108 L140,108 Z", "#C4841F"))
    f.append(cheio(elipse(100, 108, 66, 25), "#F0C445"))
    f.append(cheio(elipse(100, 106, 58, 20), "#F8D768"))
    # o furo
    f.append(cheio(elipse(100, 106, 21, 8), "#B97E1C"))
    f.append(cheio(elipse(100, 108.5, 16, 5), "#8F5F12"))
    for x, y, r in [(62, 102, 2.6), (78, 116, 2.2), (124, 118, 2.6), (140, 104, 2.2),
                    (112, 92, 2), (84, 93, 2.2), (136, 96, 1.8), (66, 112, 1.8)]:
        f.append(cheio(circulo(x, y, r), "#FCEBAB"))
    return f


def tapioca():
    f = [fundo("#FAD9B8"), sombra(100, 162, 72)]
    f.append(cheio(elipse(100, 150, 80, 13), BRANCO))
    f.append(traco(elipse(100, 150, 62, 8.5), "#E9EDF2", 2.4))
    # o recheio aparece na borda
    f.append(cheio("M34,128 Q100,146 166,128 L164,137 Q100,156 36,137 Z", "#F3C54B"))
    for x, y in [(58, 140), (92, 146), (126, 144), (150, 138)]:
        f.append(cheio(elipse(x, y, 5, 3.2), "#F9DC7E"))
    # o disco de goma, dobrado ao meio
    f.append(cheio("M32,130 A68,68 0 0,1 168,130 Q100,146 32,130 Z", "#E4D9C0"))
    f.append(cheio("M38,127 A62,62 0 0,1 162,127 Q100,141 38,127 Z", "#FCF9F1"))
    f.append(traco("M56,116 Q100,98 144,116", "#EEE7D6", 3))
    for x, y, r in [(74, 96, 2.2), (96, 84, 2), (118, 90, 2.4), (134, 108, 2), (88, 110, 2.2),
                    (110, 108, 1.8), (64, 112, 1.8), (104, 74, 1.8), (124, 76, 1.6)]:
        f.append(cheio(circulo(x, y, r), "#EFE7D4"))
    for x, y in [(82, 82), (128, 98), (100, 100)]:
        f.append(cheio(elipse(x, y, 5, 3), "#EFD9A6", 0.8))
    return f


def pastel():
    f = [fundo("#DCE0F5"), sombra(100, 160, 68)]
    f.append(cheio(retangulo(38, 66, 124, 86, 12), "#CE8A2A"))
    f.append(cheio(retangulo(42, 68, 116, 80, 10), "#E0A23C"))
    f.append(cheio(retangulo(52, 68, 96, 68, 8), "#EDB750"))
    # as bordas apertadas com o garfo
    for x in range(54, 150, 9):
        f.append(traco(linha(x, 139, x, 146), "#B97820", 2.6))
    for y in range(76, 136, 9):
        f.append(traco(linha(44, y, 50, y), "#B97820", 2.6))
        f.append(traco(linha(150, y, 156, y), "#B97820", 2.6))
    # as bolhas da fritura
    for x, y, rx, ry in [(78, 92, 13, 9), (118, 108, 16, 10), (92, 122, 8, 5), (132, 84, 7, 4.5)]:
        f.append(cheio(elipse(x, y, rx, ry), "#F6CD78"))
        f.append(cheio(elipse(x - rx * 0.25, y - ry * 0.3, rx * 0.4, ry * 0.3), "#FBE2A8"))
    for x, y, r in [(104, 84, 2.2), (64, 112, 2.4), (136, 124, 2.2), (100, 104, 1.8), (66, 80, 1.8)]:
        f.append(cheio(circulo(x, y, r), "#CE8A2A"))
    return f


def romeu_e_julieta():
    f = [fundo("#DDEBC8"), sombra(100, 164, 72)]
    f.append(cheio(elipse(100, 154, 80, 12), BRANCO))
    # a fatia de queijo
    f.append(cheio(retangulo(44, 104, 112, 46, 7), "#EEE6CE"))
    f.append(cheio(retangulo(44, 104, 112, 34, 7), "#FFFDF4"))
    for x, y, rx, ry in [(66, 120, 5, 3.4), (128, 114, 4, 2.8), (100, 128, 3.4, 2.4), (144, 128, 3, 2)]:
        f.append(cheio(elipse(x, y, rx, ry), "#EEE6CE"))
    # a goiabada, por cima
    f.append(cheio(retangulo(52, 66, 96, 44, 7), "#8E1522"))
    f.append(cheio(retangulo(52, 66, 96, 32, 7), "#B3202E"))
    f.append(cheio(retangulo(58, 70, 84, 9, 4.5), "#CF3A45"))
    f.append(cheio(elipse(80, 74.5, 13, 2.6), BRANCO, 0.35))
    return f


def prato_vazio():
    f = [fundo("#E3E7EC")]
    f.append(cheio(circulo(100, 102, 56), "#CBD2DA"))
    f.append(cheio(circulo(100, 98, 56), BRANCO))
    f.append(traco(circulo(100, 98, 36), "#D5DAE1", 3))
    for x, y in [(92, 92), (106, 102), (98, 108), (112, 90)]:
        f.append(cheio(circulo(x, y, 1.8), "#C7A27A"))
    # garfo
    f.append(traco(linha(26, 104, 26, 150), "#8E99A6", 5))
    for x in (19, 26, 33):
        f.append(traco(linha(x, 62, x, 84), "#8E99A6", 3.4))
    f.append(traco("M19,84 Q19,100 26,104 Q33,100 33,84", "#8E99A6", 3.4))
    # faca
    f.append(traco(linha(174, 108, 174, 150), "#8E99A6", 5))
    f.append(cheio("M171,108 L171,70 Q171,58 178,58 Q182,82 178,108 Z", "#8E99A6"))
    return f


# --- passos do brigadeiro -------------------------------------------------------
def panela(com_fogo):
    f = []
    if com_fogo:
        for x in (72, 100, 128):
            f.append(cheio(f"M{x},152 Q{x - 11},164 {x},178 Q{x + 11},164 {x},152 Z", "#F28C28"))
            f.append(cheio(f"M{x},162 Q{x - 5},169 {x},177 Q{x + 5},169 {x},162 Z", "#FFD166"))
    f.append(cheio(retangulo(148, 112, 40, 10, 5), "#3A4048"))
    f.append(cheio("M50,104 L150,104 L146,146 Q145,156 135,156 L65,156 Q55,156 54,146 Z",
                   "#73808F"))
    f.append(cheio("M126,104 L150,104 L146,146 Q145,156 135,156 L120,156 Z", "#5F6B79"))
    f.append(cheio(retangulo(44, 98, 112, 10, 5), "#98A5B3"))
    return f


def panela_ingredientes():
    f = [fundo("#F9D9C5")]
    f += panela(com_fogo=False)
    # lata de leite condensado
    f.append(cheio(retangulo(52, 34, 38, 50, 5), "#F4F6F8"))
    f.append(cheio(retangulo(52, 48, 38, 22, 0), "#3D7FC1"))
    f.append(cheio(elipse(71, 59, 9, 6), BRANCO))
    f.append(cheio(elipse(71, 35, 19, 4.5), "#C9D1D9"))
    # barra de chocolate
    f.append(cheio(retangulo(108, 38, 42, 46, 5), CHOCOLATE))
    f.append(traco(linha(122, 40, 122, 82), CHOCOLATE_ESCURO, 2.4))
    f.append(traco(linha(136, 40, 136, 82), CHOCOLATE_ESCURO, 2.4))
    f.append(traco(linha(110, 53, 148, 53), CHOCOLATE_ESCURO, 2.4))
    f.append(traco(linha(110, 68, 148, 68), CHOCOLATE_ESCURO, 2.4))
    return f


def panela_mexendo():
    f = [fundo("#FBE2B4")]
    f += panela(com_fogo=True)
    f.append(cheio(elipse(100, 103, 50, 6), CHOCOLATE))
    # colher de pau
    f.append(traco(linha(134, 36, 108, 100), "#C9945A", 9))
    f.append(traco(linha(134, 36, 108, 100), "#DDB07A", 3.4))
    # vapor
    for x in (62, 84):
        f.append(traco(f"M{x},84 q-7,-9 0,-18 q7,-9 0,-18 q-7,-9 0,-18", BRANCO, 4.4, 0.85))
    return f


def bolinhas():
    f = [fundo("#D7E5F8"), sombra(100, 160, 78, 9)]
    f.append(cheio(elipse(100, 132, 84, 26), "#E9EDF2"))
    f.append(cheio(elipse(100, 128, 84, 26), BRANCO))
    f.append(traco(elipse(100, 128, 62, 17), "#DFE4EA", 2.4))
    for cx, cy in [(64, 104), (100, 96), (136, 104), (82, 124), (118, 124)]:
        f += bola_de_chocolate(cx, cy, 19)
    return f


DESENHOS = {
    "brigadeiro": brigadeiro,
    "pao_de_queijo": pao_de_queijo,
    "bolo_de_cenoura": bolo_de_cenoura,
    "pudim": pudim,
    "coxinha": coxinha,
    "acai": acai,
    "beijinho": beijinho,
    "quindim": quindim,
    "bolo_de_fuba": bolo_de_fuba,
    "tapioca": tapioca,
    "pastel": pastel,
    "romeu_e_julieta": romeu_e_julieta,
    "prato_vazio": prato_vazio,
    "panela_ingredientes": panela_ingredientes,
    "panela_mexendo": panela_mexendo,
    "bolinhas": bolinhas,
}


# --- saída --------------------------------------------------------------------
def para_svg(formas) -> str:
    linhas = ['<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 200 200">']
    for f in formas:
        if "fill" in f:
            alfa = f' fill-opacity="{n(f["alfa"])}"' if f["alfa"] < 1 else ""
            linhas.append(f'  <path d="{f["d"]}" fill="{f["fill"]}"{alfa}/>')
        else:
            alfa = f' stroke-opacity="{n(f["alfa"])}"' if f["alfa"] < 1 else ""
            linhas.append(f'  <path d="{f["d"]}" fill="none" stroke="{f["stroke"]}" '
                          f'stroke-width="{n(f["largura"])}" stroke-linecap="round" '
                          f'stroke-linejoin="round"{alfa}/>')
    linhas.append("</svg>")
    return "\n".join(linhas) + "\n"


def caminhos_android(formas, recuo="    ") -> list[str]:
    linhas = []
    for f in formas:
        linhas.append(f"{recuo}<path")
        linhas.append(f'{recuo}    android:pathData="{f["d"]}"')
        if "fill" in f:
            if f["alfa"] < 1:
                linhas.append(f'{recuo}    android:fillAlpha="{n(f["alfa"])}"')
            linhas.append(f'{recuo}    android:fillColor="{f["fill"]}" />')
        else:
            if f["alfa"] < 1:
                linhas.append(f'{recuo}    android:strokeAlpha="{n(f["alfa"])}"')
            linhas.append(f'{recuo}    android:strokeColor="{f["stroke"]}"')
            linhas.append(f'{recuo}    android:strokeLineCap="round"')
            linhas.append(f'{recuo}    android:strokeLineJoin="round"')
            linhas.append(f'{recuo}    android:strokeWidth="{n(f["largura"])}" />')
    return linhas


def para_android(formas) -> str:
    linhas = [
        '<vector xmlns:android="http://schemas.android.com/apk/res/android"',
        '    android:width="200dp"',
        '    android:height="200dp"',
        '    android:viewportWidth="200"',
        '    android:viewportHeight="200">',
    ]
    linhas += caminhos_android(formas)
    linhas.append("</vector>")
    return "\n".join(linhas) + "\n"


# --- PNG ----------------------------------------------------------------------
# As imagens da API do curso (docs/api/imagens) são PNG: é o que o Coil baixa nos apps.
# Para desenhá-las, cada caminho vira uma lista de pontos, pintada com o Pillow.
_PEDACOS = re.compile(r"[MmLlHhVvQqCcAaZz]|-?(?:\d+\.?\d*|\.\d+)")


def _arco(x1, y1, rx, ry, giro, grande, horario, x2, y2, passos=28):
    """Pontos de um arco de elipse do SVG, do ponto atual até (x2, y2)."""
    if rx == 0 or ry == 0 or (x1 == x2 and y1 == y2):
        return [(x2, y2)]
    giro = math.radians(giro)
    c, s = math.cos(giro), math.sin(giro)
    dx, dy = (x1 - x2) / 2, (y1 - y2) / 2
    xl, yl = c * dx + s * dy, -s * dx + c * dy
    rx, ry = abs(rx), abs(ry)
    folga = (xl / rx) ** 2 + (yl / ry) ** 2
    if folga > 1:
        rx, ry = rx * math.sqrt(folga), ry * math.sqrt(folga)
    em_cima = rx * rx * ry * ry - rx * rx * yl * yl - ry * ry * xl * xl
    embaixo = rx * rx * yl * yl + ry * ry * xl * xl
    k = math.sqrt(max(0.0, em_cima / embaixo)) * (-1 if grande == horario else 1)
    cxl, cyl = k * rx * yl / ry, -k * ry * xl / rx
    cx = c * cxl - s * cyl + (x1 + x2) / 2
    cy = s * cxl + c * cyl + (y1 + y2) / 2
    ux, uy = (xl - cxl) / rx, (yl - cyl) / ry
    vx, vy = (-xl - cxl) / rx, (-yl - cyl) / ry
    inicio = math.atan2(uy, ux)
    abertura = math.atan2(ux * vy - uy * vx, ux * vx + uy * vy)
    if not horario and abertura > 0:
        abertura -= 2 * math.pi
    elif horario and abertura < 0:
        abertura += 2 * math.pi
    pontos = []
    for i in range(1, passos + 1):
        t = inicio + abertura * i / passos
        pontos.append((c * rx * math.cos(t) - s * ry * math.sin(t) + cx,
                       s * rx * math.cos(t) + c * ry * math.sin(t) + cy))
    return pontos


def contornos(d: str) -> list[tuple[list[tuple[float, float]], bool]]:
    """Os contornos de um caminho: listas de pontos, cada uma com um aviso de 'fechado'."""
    pedacos = _PEDACOS.findall(d)
    saida, atual = [], []
    x = y = x0 = y0 = 0.0
    i, comando = 0, ""

    def numeros(quantos):
        nonlocal i
        valores = [float(v) for v in pedacos[i:i + quantos]]
        i += quantos
        return valores

    while i < len(pedacos):
        if pedacos[i].isalpha():
            comando = pedacos[i]
            i += 1
        relativo, letra = comando.islower(), comando.upper()
        bx, by = (x, y) if relativo else (0.0, 0.0)
        if letra == "Z":
            if atual:
                saida.append((atual, True))
            atual, x, y = [], x0, y0
            continue
        if letra == "M":
            if atual:
                saida.append((atual, False))
            px, py = numeros(2)
            x, y = bx + px, by + py
            x0, y0, atual = x, y, [(x, y)]
            comando = "l" if relativo else "L"
            continue
        if not atual:
            atual = [(x, y)]
        if letra == "L":
            px, py = numeros(2)
            x, y = bx + px, by + py
            atual.append((x, y))
        elif letra == "H":
            x = bx + numeros(1)[0]
            atual.append((x, y))
        elif letra == "V":
            y = by + numeros(1)[0]
            atual.append((x, y))
        elif letra == "Q":
            ax, ay, px, py = numeros(4)
            ax, ay, px, py = bx + ax, by + ay, bx + px, by + py
            for k in range(1, 21):
                t = k / 20
                atual.append(((1 - t) ** 2 * x + 2 * (1 - t) * t * ax + t * t * px,
                              (1 - t) ** 2 * y + 2 * (1 - t) * t * ay + t * t * py))
            x, y = px, py
        elif letra == "C":
            ax, ay, cx, cy, px, py = numeros(6)
            ax, ay, cx, cy, px, py = bx + ax, by + ay, bx + cx, by + cy, bx + px, by + py
            for k in range(1, 29):
                t = k / 28
                u = 1 - t
                atual.append((u ** 3 * x + 3 * u * u * t * ax + 3 * u * t * t * cx + t ** 3 * px,
                              u ** 3 * y + 3 * u * u * t * ay + 3 * u * t * t * cy + t ** 3 * py))
            x, y = px, py
        elif letra == "A":
            rx, ry, giro, grande, horario, px, py = numeros(7)
            px, py = bx + px, by + py
            atual += _arco(x, y, rx, ry, giro, bool(grande), bool(horario), px, py)
            x, y = px, py
    if atual:
        saida.append((atual, False))
    return saida


def para_png(formas, lado: int = 512, capricho: int = 4):
    """A ilustração como imagem do Pillow, quadrada e com o fundo inteiro colorido.

    O círculo de fundo, que é a primeira forma de cada desenho, vira a cor da imagem toda:
    assim ela pode ser cortada em círculo ou com cantos arredondados em qualquer tela.
    """
    from PIL import Image, ImageDraw

    grande = lado * capricho
    escala = grande / 200
    imagem = Image.new("RGB", (grande, grande), formas[0]["fill"])
    for f in formas[1:]:
        mascara = Image.new("L", (grande, grande), 0)
        lapis = ImageDraw.Draw(mascara)
        tom = round(255 * f["alfa"])
        for pontos, fechado in contornos(f["d"]):
            pontos = [(px * escala, py * escala) for px, py in pontos]
            if "fill" in f:
                if len(pontos) >= 3:
                    lapis.polygon(pontos, fill=tom)
                continue
            largura = f["largura"] * escala
            if fechado:
                pontos = pontos + pontos[:2]
            lapis.line(pontos, fill=tom, width=round(largura), joint="curve")
            raio = largura / 2
            for px, py in (pontos[0], pontos[-1]):
                lapis.ellipse((px - raio, py - raio, px + raio, py + raio), fill=tom)
        imagem.paste(f.get("fill") or f["stroke"], (0, 0), mascara)
    return imagem.resize((lado, lado), Image.LANCZOS)


def icone_do_app() -> str:
    """Primeiro plano do ícone adaptável (108 x 108): o brigadeiro, sem o círculo de fundo."""
    formas = brigadeiro()[2:]
    linhas = [
        '<vector xmlns:android="http://schemas.android.com/apk/res/android"',
        '    android:width="108dp"',
        '    android:height="108dp"',
        '    android:viewportWidth="108"',
        '    android:viewportHeight="108">',
        "    <group",
        '        android:scaleX="0.44"',
        '        android:scaleY="0.44"',
        '        android:translateX="10"',
        '        android:translateY="7.6">',
    ]
    linhas += caminhos_android(formas, recuo="        ")
    linhas += ["    </group>", "</vector>"]
    return "\n".join(linhas) + "\n"


def main() -> None:
    (SAIDA / "android").mkdir(parents=True, exist_ok=True)
    gerados = {}
    for nome, desenho in DESENHOS.items():
        formas = desenho()
        (SAIDA / f"{nome}.svg").write_text(para_svg(formas), encoding="utf-8")
        gerados[f"{nome}.xml"] = para_android(formas)
    gerados["ic_launcher_foreground.xml"] = icone_do_app()
    for arquivo, conteudo in gerados.items():
        (SAIDA / "android" / arquivo).write_text(conteudo, encoding="utf-8")
    print(f"{len(DESENHOS)} ilustrações em {SAIDA.relative_to(RAIZ)}/")

    if "--apps" in sys.argv:
        atualizados = 0
        for pasta in ("exercicios", "solucoes"):
            for destino in (RAIZ / pasta).glob("*/app/src/main/res/drawable/*.xml"):
                if destino.name in gerados:
                    destino.write_text(gerados[destino.name], encoding="utf-8")
                    atualizados += 1
        print(f"{atualizados} cópias atualizadas nos apps")


if __name__ == "__main__":
    main()
