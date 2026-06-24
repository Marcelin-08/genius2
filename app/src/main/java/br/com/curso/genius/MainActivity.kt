
2.  Crie os outros três arquivos na pasta `drawable` alterando apenas as cores e os cantos correspondentes para formar o círculo central (conforme os códigos completos disponíveis na seção **Gabarito** ao final do guia).

---

## 🎨 Passo 4: O Console de Jogo (XML)

Desenharemos a mesa preta esférica do console combinando `ConstraintLayout` para o cabeçalho e `FrameLayout` empilhando a borda redonda externa e o núcleo de texto central.

Abra `app > src > main > res > layout > activity_main.xml` e cole o código de design completo fornecido no **Gabarito**.

---

## 🧠 Passo 5: Lógica Principal com Coroutines (Kotlin)

A grande estrela da lógica deste app é o uso de **suspend functions** e o temporizador `delay()` de coroutines para piscar os botões sequencialmente sem bloquear a tela do celular.

Abra o arquivo de lógica em Kotlin: `app > src > main > java > br > com > curso > genius > MainActivity.kt` e codifique o fluxo com base no **Gabarito Oficial**.

---

## 🛠️ Requisitos de Configuração e Solução de Problemas

### 1. Suporte ao Kotlin e ViewBinding
Se o compilador reclamar que a classe `ActivityMainBinding` não existe, clique no menu superior `Build > Clean Project` e depois em `Build > Rebuild Project` para forçar o Android Studio a gerá-la.

---

## 📸 Resultado Esperado

Veja como sua tela deve ficar ao final deste projeto:

![Tela inicial do Genius Gamer](./screenshot_p03.png)
![Tela inicial do desafio Simon](./screenshot_genius_pro.png)
![Fase "Observe a sequência" em andamento](./screenshot_genius_classic.png)
![Fase "Sua vez!" — repita a sequência](./screenshot_genius_final.png)
![Tela de Game Over](./screenshot_genius_ultra.png)

---

## 🏆 Desafios para você (Upgrade!)
*   **Velocidade Dinâmica**: Faça com que o intervalo da piscada de cores diminua proporcionalmente à medida que o jogador avança de Level, tornando o jogo frenético em níveis altos!

---

# 📖 Gabarito Oficial de Código (Para Conferência)

### 📄 Layout Completo (`activity_main.xml`)
Disponível em: `app/src/main/res/layout/activity_main.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout xmlns:android="http://schemas.android.com/apk/res/android"
xmlns:app="http://schemas.android.com/apk/res-auto"
android:layout_width="match_parent"
android:layout_height="match_parent"
android:background="#050505"
android:padding="16dp">

<!-- Cabeçalho com Placar Moderno -->
<LinearLayout
android:id="@+id/header"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:orientation="horizontal"
android:gravity="center"
app:layout_constraintTop_toTopOf="parent"
android:layout_marginTop="20dp"
android:background="#1A1A1A"
android:padding="12dp">

<TextView
android:id="@+id/txt_score"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="LEVEL: 0"
android:textColor="#00E676"
android:textSize="20sp"
android:textStyle="bold"
android:layout_marginEnd="40dp"/>

<TextView
android:id="@+id/txt_high_score"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="BEST: 0"
android:textColor="#FFC107"
android:textSize="20sp"
android:textStyle="bold" />
</LinearLayout>

<TextView
android:id="@+id/txt_status"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="OBSERVE A SEQUÊNCIA"
android:textColor="#888888"
android:textSize="16sp"
android:letterSpacing="0.1"
android:layout_marginTop="16dp"
app:layout_constraintTop_toBottomOf="@+id/header"
app:layout_constraintStart_toStartOf="parent"
app:layout_constraintEnd_toEndOf="parent" />

<!-- CONSOLE SIMON PRO (Base com profundidade) -->
<FrameLayout
android:id="@+id/console_outer"
android:layout_width="360dp"
android:layout_height="360dp"
android:background="@drawable/center_circle"
android:backgroundTint="#000000"
android:padding="8dp"
app:layout_constraintBottom_toTopOf="@+id/btn_start"
app:layout_constraintEnd_toEndOf="parent"
app:layout_constraintStart_toStartOf="parent"
app:layout_constraintTop_toBottomOf="@+id/txt_status">

<FrameLayout
android:layout_width="match_parent"
android:layout_height="match_parent"
android:background="@drawable/center_circle"
android:backgroundTint="#1A1A1A"
android:padding="15dp">

<androidx.constraintlayout.widget.ConstraintLayout
android:layout_width="match_parent"
android:layout_height="match_parent">

<Button
android:id="@+id/btn_verde"
android:layout_width="150dp"
android:layout_height="150dp"
android:background="@drawable/quadrant_green"
app:backgroundTint="@null"
app:layout_constraintStart_toStartOf="parent"
app:layout_constraintTop_toTopOf="parent"
android:layout_margin="3dp" />

<Button
android:id="@+id/btn_vermelho"
android:layout_width="150dp"
android:layout_height="150dp"
android:background="@drawable/quadrant_red"
app:backgroundTint="@null"
app:layout_constraintEnd_toEndOf="parent"
app:layout_constraintTop_toTopOf="parent"
android:layout_margin="3dp" />

<Button
android:id="@+id/btn_amarelo"
android:layout_width="150dp"
android:layout_height="150dp"
android:background="@drawable/quadrant_yellow"
app:backgroundTint="@null"
app:layout_constraintBottom_toBottomOf="parent"
app:layout_constraintStart_toStartOf="parent"
android:layout_margin="3dp" />

<Button
android:id="@+id/btn_azul"
android:layout_width="150dp"
android:layout_height="150dp"
android:background="@drawable/quadrant_blue"
app:backgroundTint="@null"
app:layout_constraintBottom_toBottomOf="parent"
app:layout_constraintEnd_toEndOf="parent"
android:layout_margin="3dp" />

<!-- HUB CENTRAL DETALHADO -->
<View
android:layout_width="140dp"
android:layout_height="140dp"
android:background="@drawable/center_circle"
android:backgroundTint="#000000"
app:layout_constraintTop_toTopOf="parent"
app:layout_constraintBottom_toBottomOf="parent"
app:layout_constraintStart_toStartOf="parent"
app:layout_constraintEnd_toEndOf="parent" />

<!-- Botão Fake de Power -->
<View
android:id="@+id/power_btn"
android:layout_width="30dp"
android:layout_height="15dp"
android:layout_marginBottom="45dp"
android:background="@android:drawable/editbox_dropdown_light_frame"
android:backgroundTint="#333333"
app:layout_constraintBottom_toBottomOf="parent"
app:layout_constraintTop_toTopOf="parent"
app:layout_constraintStart_toStartOf="parent"
app:layout_constraintEnd_toEndOf="parent" />

<TextView
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="SIMON"
android:textColor="#FFFFFF"
android:textSize="28sp"
android:textStyle="bold"
android:textAllCaps="true"
android:letterSpacing="0.1"
android:fontFamily="sans-serif-black"
app:layout_constraintTop_toBottomOf="@+id/power_btn"
app:layout_constraintStart_toStartOf="parent"
app:layout_constraintEnd_toEndOf="parent"
android:layout_marginTop="4dp" />

</androidx.constraintlayout.widget.ConstraintLayout>
</FrameLayout>
</FrameLayout>

<Button
android:id="@+id/btn_start"
android:layout_width="match_parent"
android:layout_height="65dp"
android:layout_marginBottom="20dp"
android:backgroundTint="#00E676"
android:text="INICIAR DESAFIO"
android:textColor="#000000"
android:textSize="18sp"
android:textStyle="bold"
app:layout_constraintBottom_toBottomOf="parent"
app:layout_constraintEnd_toEndOf="parent"
app:layout_constraintStart_toStartOf="parent" />

</androidx.constraintlayout.widget.ConstraintLayout>

2.  Crie os outros três arquivos na pasta `drawable` alterando apenas as cores e os cantos correspondentes para formar o círculo central (conforme os códigos completos disponíveis na seção **Gabarito** ao final do guia).

---

## 🎨 Passo 4: O Console de Jogo (XML)

Desenharemos a mesa preta esférica do console combinando `ConstraintLayout` para o cabeçalho e `FrameLayout` empilhando a borda redonda externa e o núcleo de texto central.

Abra `app > src > main > res > layout > activity_main.xml` e cole o código de design completo fornecido no **Gabarito**.

---

## 🧠 Passo 5: Lógica Principal com Coroutines (Kotlin)

A grande estrela da lógica deste app é o uso de **suspend functions** e o temporizador `delay()` de coroutines para piscar os botões sequencialmente sem bloquear a tela do celular.

Abra o arquivo de lógica em Kotlin: `app > src > main > java > br > com > curso > genius > MainActivity.kt` e codifique o fluxo com base no **Gabarito Oficial**.

---

## 🛠️ Requisitos de Configuração e Solução de Problemas

### 1. Suporte ao Kotlin e ViewBinding
Se o compilador reclamar que a classe `ActivityMainBinding` não existe, clique no menu superior `Build > Clean Project` e depois em `Build > Rebuild Project` para forçar o Android Studio a gerá-la.

---

## 📸 Resultado Esperado

Veja como sua tela deve ficar ao final deste projeto:

![Tela inicial do Genius Gamer](./screenshot_p03.png)
![Tela inicial do desafio Simon](./screenshot_genius_pro.png)
![Fase "Observe a sequência" em andamento](./screenshot_genius_classic.png)
![Fase "Sua vez!" — repita a sequência](./screenshot_genius_final.png)
![Tela de Game Over](./screenshot_genius_ultra.png)

---

## 🏆 Desafios para você (Upgrade!)
*   **Velocidade Dinâmica**: Faça com que o intervalo da piscada de cores diminua proporcionalmente à medida que o jogador avança de Level, tornando o jogo frenético em níveis altos!

---

# 📖 Gabarito Oficial de Código (Para Conferência)

### 📄 Layout Completo (`activity_main.xml`)
Disponível em: `app/src/main/res/layout/activity_main.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout xmlns:android="http://schemas.android.com/apk/res/android"
xmlns:app="http://schemas.android.com/apk/res-auto"
android:layout_width="match_parent"
android:layout_height="match_parent"
android:background="#050505"
android:padding="16dp">

<!-- Cabeçalho com Placar Moderno -->
<LinearLayout
android:id="@+id/header"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:orientation="horizontal"
android:gravity="center"
app:layout_constraintTop_toTopOf="parent"
android:layout_marginTop="20dp"
android:background="#1A1A1A"
android:padding="12dp">

<TextView
android:id="@+id/txt_score"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="LEVEL: 0"
android:textColor="#00E676"
android:textSize="20sp"
android:textStyle="bold"
android:layout_marginEnd="40dp"/>

<TextView
android:id="@+id/txt_high_score"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="BEST: 0"
android:textColor="#FFC107"
android:textSize="20sp"
android:textStyle="bold" />
</LinearLayout>

<TextView
android:id="@+id/txt_status"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="OBSERVE A SEQUÊNCIA"
android:textColor="#888888"
android:textSize="16sp"
android:letterSpacing="0.1"
android:layout_marginTop="16dp"
app:layout_constraintTop_toBottomOf="@+id/header"
app:layout_constraintStart_toStartOf="parent"
app:layout_constraintEnd_toEndOf="parent" />

<!-- CONSOLE SIMON PRO (Base com profundidade) -->
<FrameLayout
android:id="@+id/console_outer"
android:layout_width="360dp"
android:layout_height="360dp"
android:background="@drawable/center_circle"
android:backgroundTint="#000000"
android:padding="8dp"
app:layout_constraintBottom_toTopOf="@+id/btn_start"
app:layout_constraintEnd_toEndOf="parent"
app:layout_constraintStart_toStartOf="parent"
app:layout_constraintTop_toBottomOf="@+id/txt_status">

<FrameLayout
android:layout_width="match_parent"
android:layout_height="match_parent"
android:background="@drawable/center_circle"
android:backgroundTint="#1A1A1A"
android:padding="15dp">

<androidx.constraintlayout.widget.ConstraintLayout
android:layout_width="match_parent"
android:layout_height="match_parent">

<Button
android:id="@+id/btn_verde"
android:layout_width="150dp"
android:layout_height="150dp"
android:background="@drawable/quadrant_green"
app:backgroundTint="@null"
app:layout_constraintStart_toStartOf="parent"
app:layout_constraintTop_toTopOf="parent"
android:layout_margin="3dp" />

<Button
android:id="@+id/btn_vermelho"
android:layout_width="150dp"
android:layout_height="150dp"
android:background="@drawable/quadrant_red"
app:backgroundTint="@null"
app:layout_constraintEnd_toEndOf="parent"
app:layout_constraintTop_toTopOf="parent"
android:layout_margin="3dp" />

<Button
android:id="@+id/btn_amarelo"
android:layout_width="150dp"
android:layout_height="150dp"
android:background="@drawable/quadrant_yellow"
app:backgroundTint="@null"
app:layout_constraintBottom_toBottomOf="parent"
app:layout_constraintStart_toStartOf="parent"
android:layout_margin="3dp" />

<Button
android:id="@+id/btn_azul"
android:layout_width="150dp"
android:layout_height="150dp"
android:background="@drawable/quadrant_blue"
app:backgroundTint="@null"
app:layout_constraintBottom_toBottomOf="parent"
app:layout_constraintEnd_toEndOf="parent"
android:layout_margin="3dp" />

<!-- HUB CENTRAL DETALHADO -->
<View
android:layout_width="140dp"
android:layout_height="140dp"
android:background="@drawable/center_circle"
android:backgroundTint="#000000"
app:layout_constraintTop_toTopOf="parent"
app:layout_constraintBottom_toBottomOf="parent"
app:layout_constraintStart_toStartOf="parent"
app:layout_constraintEnd_toEndOf="parent" />

<!-- Botão Fake de Power -->
<View
android:id="@+id/power_btn"
android:layout_width="30dp"
android:layout_height="15dp"
android:layout_marginBottom="45dp"
android:background="@android:drawable/editbox_dropdown_light_frame"
android:backgroundTint="#333333"
app:layout_constraintBottom_toBottomOf="parent"
app:layout_constraintTop_toTopOf="parent"
app:layout_constraintStart_toStartOf="parent"
app:layout_constraintEnd_toEndOf="parent" />

<TextView
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="SIMON"
android:textColor="#FFFFFF"
android:textSize="28sp"
android:textStyle="bold"
android:textAllCaps="true"
android:letterSpacing="0.1"
android:fontFamily="sans-serif-black"
app:layout_constraintTop_toBottomOf="@+id/power_btn"
app:layout_constraintStart_toStartOf="parent"
app:layout_constraintEnd_toEndOf="parent"
android:layout_marginTop="4dp" />

</androidx.constraintlayout.widget.ConstraintLayout>
</FrameLayout>
</FrameLayout>

<Button
android:id="@+id/btn_start"
android:layout_width="match_parent"
android:layout_height="65dp"
android:layout_marginBottom="20dp"
android:backgroundTint="#00E676"
android:text="INICIAR DESAFIO"
android:textColor="#000000"
android:textSize="18sp"
android:textStyle="bold"
app:layout_constraintBottom_toBottomOf="parent"
app:layout_constraintEnd_toEndOf="parent"
app:layout_constraintStart_toStartOf="parent" />

</androidx.constraintlayout.widget.ConstraintLayout>
