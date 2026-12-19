package com.carsgooner.djpizdos;

import android.app.*;
import android.os.*;
import android.content.*;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.view.*;
import android.view.inputmethod.*;
import android.widget.*;
import android.text.*;
import org.json.JSONArray;
import java.util.*;
package com.carsgooner.djpizdos;

import android.app.*;
import android.os.*;
import android.content.*;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.view.*;
import android.view.inputmethod.*;
import android.widget.*;
import android.text.*;
import org.json.JSONArray;
import java.util.*;

public class MainActivity extends Activity {

    private final Random random = new Random();

    private SharedPreferences prefs;

    private int mode = 0;
    private boolean adult = false;
    private long count = 0;

    private String result = "";
    private String currentName = "";
    private String currentWord = "";

    private final int BG = Color.rgb(246,241,226);
    private final int BLACK = Color.rgb(19,19,19);
    private final int ORANGE = Color.rgb(255,91,18);
    private final int RED = Color.rgb(218,44,24);
    private final int GRAY = Color.rgb(105,102,96);
    private final int LIGHT = Color.rgb(227,221,207);
    private final int WHITE = Color.rgb(255,250,235);

    private LinearLayout columns, left, right, inputBox;

    private TextView djButton, artistButton, nameView;
    private TextView wordView, numberView, favoriteButton;
    private TextView hallButton, counter, generateButton;
    private TextView liveView, databaseView;

    private EditText input;

    private Switch adultSwitch;

    private WaveView wave;

    private final String[] names = (
        "Ваня Иван Ванёк Ванюша Иванушка " +
        "Борис Боря Борян Борька Борислав " +
        "Миша Михаил Мишаня Мишка Михалыч " +
        "Андрей Андрюха Андрюша Андрон " +
        "Максим Макс Максик Максон Максимыч " +
        "Дмитрий Дима Димон Димас Димыч " +
        "Александр Саша Саня Санёк Санёчек " +
        "Алексей Лёша Лёха Лёшка Алекс " +
        "Сергей Серёга Серый Сергунька Серёжа " +
        "Владимир Вова Вован Володя Вовчик " +
        "Владислав Влад Владик Владос " +
        "Олег Олежка Олежа Олежек " +
        "Валерий Валера Валерон Валерьян " +
        "Виталий Виталик Виталя Витёк " +
        "Виктор Витя Витюша Викторыч " +
        "Артём Тёма Артёмка Артемий " +
        "Антон Антоха Антошка Антонио " +
        "Евгений Женя Жека Женька Женёк " +
        "Егор Егорка Егорий Егорушка " +
        "Кирилл Кирюха Киря Кирюша " +
        "Денис Дениска Дэн Денчик " +
        "Николай Коля Колян Николаша " +
        "Павел Паша Пашка Пашок Павлик " +
        "Пётр Петя Петька Петруха " +
        "Роман Рома Ромыч Ромка Ромарио " +
        "Тимофей Тима Тимоха Тимур " +
        "Руслан Русик Руся Рустам " +
        "Константин Костя Костян Костик " +
        "Григорий Гриша Гриня Григорич " +
        "Георгий Гоша Жора Жорик " +
        "Игорь Игорёк Игорян Игорюха " +
        "Илья Илюха Илюша Илюшка " +
        "Никита Никитос Никитка Никитич " +
        "Василий Вася Васёк Василич " +
        "Валентин Валя Валентос " +
        "Леонид Лёня Леон Леонидыч " +
        "Геннадий Гена Генчик Генка " +
        "Анатолий Толя Толик Толян " +
        "Фёдор Федя Федос Федот " +
        "Семён Сёма Семёныч Сёмка " +
        "Ярослав Ярик Слава Славик " +
        "Арсений Сеня Арсен Аркадий " +
        "Артур Артурчик Аркаша Аркадич " +
        "Матвей Матюха Марк Марик " +
        "Даниил Даня Данёк Данила Данил " +
        "Давид Кирюха Герман Глеб " +
        "Захар Мирон Савелий Степан Стёпа " +
        "Юрий Юра Юрик Юрец Яша Яков " +
        "Эдуард Эдик Эдгар Альберт Альбик " +
        "Вениамин Веня Вадим Вадик Вадос " +
        "Богдан Бодя Назар Платон Родион " +
        "Дед Батя Дядя Борисыч Петрович " +
        "Михалыч Иваныч Палыч Кузьмич " +
        "Семёныч Сергеич Николаич Валерыч " +
        "Кузя Кузьма Прохор Иннокентий " +
        "Кеша Афанасий Филипп Филя Тихон " +
        "Мария Маша Машенька Маруся " +
        "Анна Аня Анюта Анютка Анечка " +
        "Екатерина Катя Катюха Катюша " +
        "Наталья Наташа Натаха Натали " +
        "Ольга Оля Олечка Олюшка " +
        "Татьяна Таня Танюха Танечка " +
        "Елена Лена Леночка Ленок " +
        "Дарья Даша Дашка Дашуля " +
        "Анастасия Настя Настюха Настёна " +
        "Юлия Юля Юлька Юлечка " +
        "Виктория Вика Викуля Витория " +
        "Кристина Крис Кристинка " +
        "Алина Алиса Алёна Алёнка " +
        "Ирина Ира Ирка Иришка " +
        "Светлана Света Светка Светочка " +
        "Вероника Ника Вероничка " +
        "Полина Поля Полинка " +
        "Ксения Ксюша Ксюха Ксюшка " +
        "София Соня Сонечка " +
        "Елизавета Лиза Лизка Лизонька " +
        "Марина Маринка Мариша " +
        "Надежда Надя Надюха " +
        "Валентина Валюшка Валечка " +
        "Людмила Люда Люся Людочка " +
        "Лариса Лара Лариска " +
        "Галина Галя Галочка Галина " +
        "Вера Верочка Любовь Люба Любаша " +
        "Диана Карина Каролина Арина " +
        "Евгения Жанна Жанночка Элина " +
        "Милана Милена Мила Эмилия " +
        "Оксана Зина Зинаида Тамара " +
        "Рита Маргарита Кира Яна Яночка " +
        "Алла Лилия Лиля Инга Инна " +
        "Антонина Тоня Ангелина Лина " +
        "Любава Зоя Рая Раиса " +
        "Глаша Дуня Нюра Фрося " +
        "Клавдия Клава Людка Зинка " +
        "Галинка Люська Марфа Аграфена " +
        "Беляк Смагина"
    ).split("\\s+");

    private final String[] insults = (
        "Хуеплёт Хуеглот Хуесос Хуила " +
        "Хуепутало Хуеверт Хуепровод " +
        "Хуесборник Хуевина Хуевод " +
        "Хуепад Хуевоз Хуемёт Хуепляс " +
        "Хуевик Хуедум Хуебес Хуебот " +
        "Хуеприёмник Хуекрут Хуевозка " +
        "Хуедвигатель Хуеплётка Хуерга " +
        "Мудак Мудила Мудило Мудозвон " +
        "Мудень Мудилас Мудачок Мудиластик " +
        "Мудогенератор Мудозавр Мудометр " +
        "Мудотень Мудобвон Мудописец " +
        "Долбоёб Долбоёбина Долбоящер " +
        "Долбозавр Долбоклюй Долбанат " +
        "Дебил Дебилоид Дебилушка " +
        "Еблан Еблантий Ебланоид Ебантяй " +
        "Ебучка Ебанат Ебанашка Ебалда " +
        "Ебанистика Ебатор Ебальник " +
        "Ебобо Ебобус Ебучесть Ебань " +
        "Ебометр Ебазавр Ебендя " +
        "Ебучник Ебоклюй Ебанина " +
        "Ебашер Ебашило Ебасос " +
        "Пиздец Пиздюк Пиздюлина Пиздобол " +
        "Пиздострадалец Пиздорама Пиздос " +
        "Пиздобрат Пиздотряс Пиздозвон " +
        "Пиздёж Пиздюган Пиздюль " +
        "Пиздометр Пиздолёт Пиздопад " +
        "Пиздобратия Пиздозавр Пиздёныш " +
        "Пиздатор Пиздокрыл Пиздоблюд " +
        "Пиздокрут Пиздолетчик Пиздодел " +
        "Пиздосина Пиздопровод Пиздоблиз " +
        "Пиздосборник Пиздопатия " +
        "Блядь Блядиада Блядун Блядина " +
        "Блядство Блядота Блямба " +
        "Блядоход Блядомёт Блядунчик " +
        "Блядогенератор Блядозавр " +
        "Блядовоз Блядометр Блядослов " +
        "Блядюшник Бляха Блямбец " +
        "Залупа Залупатор Залупень " +
        "Залупоид Залупас Залупыч " +
        "Залупометр Залупозавр Залупон " +
        "Залупер Залупин Залупок " +
        "Залуповоз Залупотека " +
        "Гондон Гондонище Гондольер " +
        "Говно Говнюк Говнючок Говнище " +
        "Говнокомбайн Говновоз Говномёт " +
        "Говнодав Говнобак Говнокрут " +
        "Говноед Говнарь Говняшкин " +
        "Говнопровод Говнонасос Говнокрыл " +
        "Говнозавр Говнофил Говномес " +
        "Говногеддон Говнолёт Говношлёп " +
        "Говноход Говноуловитель " +
        "Жопа Жопошник Жопогрыз Жопорук " +
        "Жопник Жопотряс Жополиз Жопоид " +
        "Жопомер Жопастик Жопозавр " +
        "Срань Срака Сруль Срач Срачельник " +
        "Засранец Засранка Обосранец " +
        "Пердун Пердёж Пердило Пердак " +
        "Пук Пукатель Пукозавр Пердолёт " +
        "Ссыкло Ссыкун Ссанина Ссыкатор " +
        "Дерьмо Дерьмовая Дерьмозавр " +
        "Уёбок Уёбище Проёб Подъёб " +
        "Разъёб Раздолбай Проебальщик " +
        "Наебалово Заебалово Заебись " +
        "Отъебись Охуеватор Похуист " +
        "Похуизм Нахлебник Нахрен " +
        "Придурок Балбес Остолоп Олух " +
        "Чмошник Чмо Упырь Чертило " +
        "Ублюдок Скотина Сволочь Поганец " +
        "Кретин Идиот Придурь Тупица " +
        "Баран Кабан Вафлёр Оболтус " +
        "Сучара Сучонок Сука Сучка " +
        "Гнида Тварь Паразит Падла " +
        "Задрот Дрочила Дрочун Дрочер " +
        "Дрочезавр Дрочильня Пиписька " +
        "Яйцеголовый Кретиноид Дуролом"
    ).split("\\s+");

    private final String[] badPrefixes = (
        "Хуе Пиздо Говно Залупо Жопо " +
        "Блядо Мудо Ебло Срако Пердо"
    ).split("\\s+");

    private final String[] badRoots = (
        "генератор комбайн завод пароход " +
        "провод насос усилитель уловитель " +
        "завр мобилист эксперт метр " +
        "навигатор космонавт водитель " +
        "секретарь начальник инженер " +
        "директор контролёр президент " +
        "магнат миллионер программист " +
        "дизайнер аналитик оператор " +
        "пылесос двигатель механизм " +
        "счётчик приёмник агрегат " +
        "магнит трактор бульдозер " +
        "каток самосвал цех " +
        "вокалист музыкант артист " +
        "рэпер продюсер танцор " +
        "фестиваль дискотека заводчик " +
        "планетянин терминатор"
    ).split("\\s+");

    private final ArrayList<String> adultWords =
            new ArrayList<>();

    private final ArrayList<String> recent =
            new ArrayList<>();

    @Override
    protected void onCreate(Bundle state) {

        super.onCreate(state);

        prefs = getSharedPreferences(
                "dj_pizdos_settings", MODE_PRIVATE
        );

        mode = prefs.getInt("mode", 0);
        adult = prefs.getBoolean("adult", false);
        count = prefs.getLong("count", 0);
        currentName = prefs.getString("name", "");
        currentWord = prefs.getString("word", "");

        LinkedHashSet<String> bad =
                new LinkedHashSet<>(Arrays.asList(insults));

        for (String prefix : badPrefixes) {
            for (String root : badRoots) {
                bad.add(prefix + root);
            }
        }

        adultWords.addAll(bad);

        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);

        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR |
                View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR
        );

        buildInterface();

        if (currentWord.isEmpty()) {
            generate();
        } else {
            result = currentName + " " + currentWord;
            refresh();
        }
    }

    private int dp(int n) {
        return Math.round(
                n * getResources().getDisplayMetrics().density
        );
    }

    private LinearLayout layout(boolean horizontal) {

        LinearLayout l = new LinearLayout(this);

        l.setOrientation(
                horizontal
                ? LinearLayout.HORIZONTAL
                : LinearLayout.VERTICAL
        );

        return l;
    }

    private void add(LinearLayout parent, View v) {

        parent.addView(v, new LinearLayout.LayoutParams(
                -1, -2
        ));
    }

    private void weight(LinearLayout parent, View v) {

        parent.addView(v, new LinearLayout.LayoutParams(
                0, -2, 1f
        ));
    }

    private void gap(LinearLayout parent, int size) {

        View v = new View(this);

        boolean row =
                parent.getOrientation() == LinearLayout.HORIZONTAL;

        parent.addView(v, new LinearLayout.LayoutParams(
                row ? dp(size) : 1,
                row ? 1 : dp(size)
        ));
    }

    private GradientDrawable shape(int color, int radius) {

        GradientDrawable d = new GradientDrawable();

        d.setColor(color);
        d.setCornerRadius(dp(radius));

        return d;
    }

    private TextView text(String s, int size, int color) {

        TextView t = new TextView(this);

        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setTypeface(Typeface.DEFAULT_BOLD);
        t.setIncludeFontPadding(false);

        return t;
    }

    private TextView button(
            String title, int background, int foreground
    ) {

        TextView t = text(title, 15, foreground);

        t.setGravity(Gravity.CENTER);
        t.setMinHeight(dp(54));
        t.setPadding(dp(8), dp(12), dp(8), dp(12));

        paintButton(t, background, foreground);

        return t;
    }

    private void paintButton(TextView t, int bg, int fg) {

        t.setTextColor(fg);

        t.setBackground(new RippleDrawable(
                ColorStateList.valueOf(0x30000000),
                shape(bg, 12),
                null
        ));
    }

    private void buildInterface() {

        ScrollView scroll = new ScrollView(this);

        scroll.setBackgroundColor(BG);
        scroll.setFillViewport(true);
        scroll.setVerticalScrollBarEnabled(false);

        if (Build.VERSION.SDK_INT >= 30) {

            getWindow().setDecorFitsSystemWindows(false);

            scroll.setOnApplyWindowInsetsListener((v, insets) -> {

                android.graphics.Insets i = insets.getInsets(
                        WindowInsets.Type.systemBars()
                        | WindowInsets.Type.displayCutout()
                        | WindowInsets.Type.ime()
                );

                v.setPadding(i.left, i.top, i.right, i.bottom);

                return insets;
            });
        }

        LinearLayout root = layout(false);

        root.setPadding(dp(20), dp(22), dp(20), dp(20));

        scroll.addView(root);

        setContentView(scroll);

        LinearLayout top = layout(true);

        weight(top, text("CARSGOONER PROD.", 12, BLACK));

        TextView version = text("VOL. 01", 12, BLACK);

        version.setGravity(Gravity.END);

        weight(top, version);

        add(root, top);

        gap(root, 15);

        columns = layout(false);

        left = layout(false);
        right = layout(false);

        columns.addView(left);
        columns.addView(right);

        add(root, columns);

        TextView logo = text("DJ", 42, ORANGE);

        logo.setTypeface(
                Typeface.create("sans-serif-black", Typeface.BOLD)
        );

        add(left, logo);

        TextView title = text("ПИЗДОС.", 52, BLACK);

        title.setTypeface(
                Typeface.create("sans-serif-black", Typeface.BOLD)
        );

        title.setLetterSpacing(-0.05f);

        add(left, title);

        gap(left, 5);

        add(left, text(
                "Талант — дело второстепенное.",
                14, GRAY
        ));

        gap(left, 22);

        LinearLayout tabs = layout(true);

        djButton = button("♫  DJ", BLACK, WHITE);

        artistButton = button("★  АРТИСТ", LIGHT, BLACK);

        weight(tabs, djButton);

        gap(tabs, 8);

        weight(tabs, artistButton);

        add(left, tabs);

        djButton.setOnClickListener(v -> selectMode(0));

        artistButton.setOnClickListener(v -> selectMode(1));

        inputBox = layout(false);

        gap(inputBox, 18);

        add(inputBox, text("ИМЯ АРТИСТА", 12, BLACK));

        gap(inputBox, 7);

        LinearLayout inputRow = layout(true);

        input = new EditText(this);

        input.setHint("Введите имя");
        input.setHintTextColor(GRAY);
        input.setTextColor(BLACK);
        input.setTextSize(17);
        input.setSingleLine(true);
        input.setBackground(shape(WHITE, 12));
        input.setPadding(dp(14), 0, dp(10), 0);
        input.setMinHeight(dp(54));

        input.setFilters(new InputFilter[]{
                new InputFilter.LengthFilter(45)
        });

        input.setInputType(
                InputType.TYPE_CLASS_TEXT |
                InputType.TYPE_TEXT_FLAG_CAP_WORDS
        );

        input.setImeOptions(EditorInfo.IME_ACTION_DONE);

        input.setText(prefs.getString("custom_name", ""));

        input.setOnEditorActionListener((v, action, event) -> {

            if (action == EditorInfo.IME_ACTION_DONE) {
                generate();
                return true;
            }

            return false;
        });

        weight(inputRow, input);

        gap(inputRow, 7);

        TextView clear = button("×", LIGHT, BLACK);

        clear.setTextSize(25);

        inputRow.addView(clear,
                new LinearLayout.LayoutParams(dp(54), dp(54))
        );

        clear.setOnClickListener(v -> {
            input.setText("");
            save();
        });

        add(inputBox, inputRow);

        gap(inputBox, 7);

        add(inputBox, text(
                "Пустое поле — случайное имя.",
                12, GRAY
        ));

        add(left, inputBox);

        gap(left, 18);

        LinearLayout card = layout(false);

        card.setBackground(shape(BLACK, 20));

        card.setPadding(dp(18), dp(18), dp(18), dp(18));

        LinearLayout cardTop = layout(true);

        liveView = text("●  LIVE", 13, ORANGE);

        numberView = text("№ 00001", 13, WHITE);

        numberView.setGravity(Gravity.END);

        weight(cardTop, liveView);
        weight(cardTop, numberView);

        add(card, cardTop);

        gap(card, 17);

        wave = new WaveView(this);

        card.addView(wave,
                new LinearLayout.LayoutParams(-1, dp(42))
        );

        gap(card, 15);

        nameView = text("DJ", 34, WHITE);

        nameView.setGravity(Gravity.CENTER);
        nameView.setTypeface(
                Typeface.create("sans-serif-black", Typeface.BOLD)
        );

        add(card, nameView);

        gap(card, 4);

        wordView = text("ЧЕРЕШНЯ", 38, ORANGE);

        wordView.setGravity(Gravity.CENTER);

        wordView.setTypeface(
                Typeface.create("sans-serif-black", Typeface.BOLD)
        );

        wordView.setLetterSpacing(-0.025f);
        wordView.setTextIsSelectable(true);

        add(card, wordView);

        gap(card, 22);

        View divider = new View(this);

        divider.setBackgroundColor(0xFF494949);

        card.addView(divider,
                new LinearLayout.LayoutParams(-1, dp(1))
        );

        gap(card, 12);

        LinearLayout bottom = layout(true);

        bottom.setGravity(Gravity.CENTER_VERTICAL);

        BarcodeView barcode = new BarcodeView(this);

        bottom.addView(barcode,
                new LinearLayout.LayoutParams(0, dp(34), 1f)
        );

        favoriteButton = button("♡", BLACK, WHITE);

        favoriteButton.setTextSize(29);

        favoriteButton.setOnClickListener(v -> favorite());

        bottom.addView(favoriteButton,
                new LinearLayout.LayoutParams(dp(60), dp(54))
        );

        add(card, bottom);

        add(right, card);

        gap(right, 13);

        generateButton = button(
                "СГЕНЕРИРОВАТЬ  ↗", ORANGE, BLACK
        );

        generateButton.setTextSize(18);
        generateButton.setMinHeight(dp(68));

        generateButton.setOnClickListener(v -> generate());

        add(right, generateButton);

        gap(right, 10);

        LinearLayout actions = layout(true);

        TextView copy = button("КОПИРОВАТЬ", LIGHT, BLACK);

        TextView share = button("ПОДЕЛИТЬСЯ", LIGHT, BLACK);

        copy.setOnClickListener(v -> copy(result));

        share.setOnClickListener(v -> share(result));

        weight(actions, copy);

        gap(actions, 8);

        weight(actions, share);

        add(right, actions);

        gap(right, 14);

        hallButton = button("♡  ЗАЛ СЛАВЫ", BLACK, WHITE);

        hallButton.setOnClickListener(v -> showHall());

        add(right, hallButton);

        gap(root, 20);

        counter = text("", 14, BLACK);

        databaseView = text("", 12, GRAY);

        add(root, counter);

        gap(root, 5);

        add(root, databaseView);

        gap(root, 18);

        View line = new View(this);

        line.setBackgroundColor(0xFFCEC7B7);

        root.addView(line,
                new LinearLayout.LayoutParams(-1, dp(1))
        );

        gap(root, 13);

        adultSwitch = new Switch(this);

        adultSwitch.setText("🔥 Состоявшийся артист");
        adultSwitch.setTextColor(BLACK);
        adultSwitch.setTextSize(16);
        adultSwitch.setTypeface(Typeface.DEFAULT_BOLD);
        adultSwitch.setChecked(adult);
        adultSwitch.setMinHeight(dp(55));

        adultSwitch.setOnCheckedChangeListener((v, checked) -> {

            adult = checked;

            generate();
        });

        add(root, adultSwitch);

        gap(root, 20);

        TextView footer = text(
                "CARSGOONER PROD.  /  DJ ПИЗДОС 1.0",
                11, GRAY
        );

        footer.setGravity(Gravity.CENTER);

        add(root, footer);

        scroll.addOnLayoutChangeListener(
                (v,l,t,r,b,ol,ot,or,ob) -> {

                    if (r - l != or - ol) {
                        applyLayout(r - l);
                    }
                }
        );

        applyLayout(
                getResources().getDisplayMetrics().widthPixels
        );
    }

    private void applyLayout(int width) {

        boolean wide = width >= dp(600);

        columns.setOrientation(
                wide ? LinearLayout.HORIZONTAL
                : LinearLayout.VERTICAL
        );

        LinearLayout.LayoutParams lp =
                new LinearLayout.LayoutParams(
                        wide ? 0 : -1,
                        -2,
                        wide ? 0.42f : 0f
                );

        LinearLayout.LayoutParams rp =
                new LinearLayout.LayoutParams(
                        wide ? 0 : -1,
                        -2,
                        wide ? 0.58f : 0f
                );

        if (wide) {

            lp.rightMargin = dp(25);

        } else {

            lp.bottomMargin = dp(2);
        }

        left.setLayoutParams(lp);

        right.setLayoutParams(rp);
    }

    private void selectMode(int next) {

        if (mode == next) return;

        mode = next;

        generate();
    }

    private String randomAdultWord() {

        if (random.nextInt(100) < 75) {
            return insults[random.nextInt(insults.length)];
        }

        return adultWords.get(
                random.nextInt(adultWords.size())
        );
    }

    private void generate() {

        String custom = input.getText().toString().trim();

        if (mode == 0) {

            currentName = "DJ";

        } else if (!custom.isEmpty()) {

            currentName = custom;

        } else {

            currentName = names[random.nextInt(names.length)];
        }

        String next = "";

        for (int i = 0; i < 60; i++) {

            if (adult && random.nextInt(100) < 70) {

                next = randomAdultWord();

            } else {

                next = WordDatabase.randomWord();
            }

            if (!recent.contains(next)
                    && !next.equals(currentWord)) {
                break;
            }
        }

        currentWord = next;

        recent.add(next);

        if (recent.size() > 70) {
            recent.remove(0);
        }

        result = currentName + " " + currentWord;

        count++;

        save();

        refresh();

        hideKeyboard();

        animateResult();

        vibrate();
    }

    private void refresh() {

        int accent = adult ? RED : ORANGE;

        inputBox.setVisibility(
                mode == 1 ? View.VISIBLE : View.GONE
        );

        paintButton(
                djButton,
                mode == 0 ? BLACK : LIGHT,
                mode == 0 ? WHITE : BLACK
        );

        paintButton(
                artistButton,
                mode == 1 ? BLACK : LIGHT,
                mode == 1 ? WHITE : BLACK
        );

        paintButton(
                generateButton,
                accent,
                adult ? WHITE : BLACK
        );

        nameView.setText(
                currentName.toUpperCase(Locale.ROOT)
        );

        wordView.setText(
                currentWord.toUpperCase(Locale.ROOT)
        );

        int len = currentWord.length();

        wordView.setTextSize(
                len <= 8 ? 39 :
                len <= 11 ? 32 :
                len <= 15 ? 25 :
                len <= 20 ? 20 : 17
        );

        nameView.setTextSize(
                currentName.length() > 15 ? 21 : 33
        );

        wordView.setTextColor(
                adult ? Color.rgb(255,85,65) : ORANGE
        );

        liveView.setText(
                adult ? "●  EXPLICIT" : "●  LIVE"
        );

        liveView.setTextColor(
                adult ? Color.rgb(255,85,65) : ORANGE
        );

        numberView.setText(
                String.format(Locale.ROOT, "№ %05d", count)
        );

        counter.setText("Создано легенд: " + count);

        databaseView.setText(
                "Слов в базе: " +
                (WordDatabase.size() +
                (adult ? adultWords.size() : 0))
        );

        adultSwitch.setTextColor(adult ? RED : BLACK);

        adultSwitch.setThumbTintList(
                ColorStateList.valueOf(
                        adult ? RED : GRAY
                )
        );

        adultSwitch.setTrackTintList(
                ColorStateList.valueOf(
                        adult ? 0x66DD3322 : 0x45000000
                )
        );

        wave.regenerate();

        updateFavorites();
    }

    private void animateResult() {

        wordView.animate().cancel();

        wordView.setScaleX(0.78f);
        wordView.setScaleY(0.78f);
        wordView.setAlpha(0f);

        wordView.animate()
                .scaleX(1f)
                .scaleY(1f)
                .alpha(1f)
                .setDuration(300)
                .setInterpolator(
                        new android.view.animation.OvershootInterpolator()
                )
                .start();

        nameView.setAlpha(0.3f);

        nameView.animate()
                .alpha(1f)
                .setDuration(220)
                .start();
    }

    private void vibrate() {

        try {

            Vibrator vibrator =
                    (Vibrator)getSystemService(VIBRATOR_SERVICE);

            if (vibrator != null && vibrator.hasVibrator()) {

                vibrator.vibrate(
                        VibrationEffect.createOneShot(
                                25,
                                VibrationEffect.DEFAULT_AMPLITUDE
                        )
                );
            }

        } catch (Exception ignored) {
        }
    }

    private void hideKeyboard() {

        InputMethodManager manager =
                (InputMethodManager)getSystemService(
                        INPUT_METHOD_SERVICE
                );

        if (manager != null) {

            manager.hideSoftInputFromWindow(
                    input.getWindowToken(), 0
            );
        }

        input.clearFocus();
    }

    private void copy(String s) {

        ClipboardManager clipboard =
                (ClipboardManager)getSystemService(
                        CLIPBOARD_SERVICE
                );

        if (clipboard != null) {

            clipboard.setPrimaryClip(
                    ClipData.newPlainText("DJ ПИЗДОС", s)
            );

            toast("Скопировано: " + s);
        }
    }

    private void share(String s) {

        Intent intent = new Intent(Intent.ACTION_SEND);

        intent.setType("text/plain");

        intent.putExtra(
                Intent.EXTRA_TEXT,
                s + "\n\nDJ ПИЗДОС\nCARSGOONER PROD."
        );

        startActivity(
                Intent.createChooser(intent, "Поделиться")
        );
    }

    private void toast(String s) {

        Toast.makeText(
                this, s, Toast.LENGTH_SHORT
        ).show();
    }

    private ArrayList<String> getFavorites(int category) {

        ArrayList<String> list = new ArrayList<>();

        try {

            JSONArray array = new JSONArray(
                    prefs.getString(
                            "favorites_" + category, "[]"
                    )
            );

            for (int i = 0; i < array.length(); i++) {

                list.add(array.getString(i));
            }

        } catch (Exception ignored) {
        }

        return list;
    }

    private void saveFavorites(
            int category, ArrayList<String> list
    ) {

        prefs.edit().putString(
                "favorites_" + category,
                new JSONArray(list).toString()
        ).apply();
    }

    private void favorite() {

        ArrayList<String> list = getFavorites(mode);

        if (list.contains(result)) {

            list.remove(result);

            toast("Удалено из Зала славы");

        } else {

            list.add(0, result);

            toast("Легенда добавлена в Зал славы!");
        }

        saveFavorites(mode, list);

        updateFavorites();

        vibrate();
    }

    private void updateFavorites() {

        boolean saved = getFavorites(mode).contains(result);

        favoriteButton.setText(saved ? "♥" : "♡");

        favoriteButton.setTextColor(saved ? ORANGE : WHITE);

        int total = getFavorites(0).size()
                + getFavorites(1).size();

        hallButton.setText(
                "★  ЗАЛ СЛАВЫ  ·  " + total
        );
    }

    private void showHall() {

        Dialog d = new Dialog(
                this,
                android.R.style.Theme_Material_Light_NoActionBar
        );

        LinearLayout root = layout(false);

        root.setPadding(dp(18), dp(45), dp(18), dp(25));

        root.setBackgroundColor(BG);

        TextView back = button("←  НАЗАД", BLACK, WHITE);

        back.setOnClickListener(v -> d.dismiss());

        add(root, back);

        gap(root, 20);

        add(root, text("ЗАЛ СЛАВЫ.", 35, BLACK));

        gap(root, 8);

        add(root, text(
                "Здесь живут легенды.",
                15, GRAY
        ));

        gap(root, 20);

        LinearLayout tabs = layout(true);

        TextView dj = button("DJ", ORANGE, BLACK);

        TextView artists = button("АРТИСТЫ", LIGHT, BLACK);

        weight(tabs, dj);

        gap(tabs, 8);

        weight(tabs, artists);

        add(root, tabs);

        gap(root, 12);

        EditText search = new EditText(this);

        search.setHint("Поиск по псевдонимам");
        search.setTextColor(BLACK);
        search.setHintTextColor(GRAY);
        search.setSingleLine(true);
        search.setBackground(shape(WHITE, 12));
        search.setPadding(dp(14), dp(15), dp(14), dp(15));

        add(root, search);

        gap(root, 15);

        ScrollView scroll = new ScrollView(this);

        LinearLayout content = layout(false);

        scroll.addView(content);

        root.addView(scroll,
                new LinearLayout.LayoutParams(-1, 0, 1f)
        );

        final int[] category = {mode};

        Runnable[] render = new Runnable[1];

        render[0] = () -> {

            content.removeAllViews();

            int section = category[0];

            paintButton(
                    dj, section == 0 ? ORANGE : LIGHT, BLACK
            );

            paintButton(
                    artists, section == 1 ? ORANGE : LIGHT, BLACK
            );

            dj.setText("DJ · " + getFavorites(0).size());

            artists.setText(
                    "АРТИСТЫ · " + getFavorites(1).size()
            );

            String query = search.getText()
                    .toString()
                    .trim()
                    .toLowerCase(Locale.ROOT);

            ArrayList<String> entries = getFavorites(section);

            int found = 0;

            for (String entry : entries) {

                if (!entry.toLowerCase(Locale.ROOT)
                        .contains(query)) {
                    continue;
                }

                found++;

                LinearLayout item = layout(false);

                item.setBackground(shape(BLACK, 14));

                item.setPadding(
                        dp(15), dp(15), dp(15), dp(15)
                );

                TextView label = text(entry, 21, WHITE);

                label.setTextIsSelectable(true);

                add(item, label);

                gap(item, 12);

                LinearLayout controls = layout(true);

                TextView c = button("КОПИЯ", ORANGE, BLACK);

                TextView s = button("↗", LIGHT, BLACK);

                TextView x = button("×", RED, WHITE);

                x.setTextSize(22);

                c.setOnClickListener(v -> copy(entry));

                s.setOnClickListener(v -> share(entry));

                x.setOnClickListener(v -> {

                    new AlertDialog.Builder(
                            MainActivity.this
                    )
                    .setTitle("Удалить псевдоним?")
                    .setMessage(entry)
                    .setPositiveButton(
                            "Удалить", (dialog, which) -> {

                                ArrayList<String> list =
                                        getFavorites(section);

                                list.remove(entry);

                                saveFavorites(section, list);

                                updateFavorites();

                                render[0].run();
                            }
                    )
                    .setNegativeButton("Отмена", null)
                    .show();
                });

                weight(controls, c);

                gap(controls, 7);

                weight(controls, s);

                gap(controls, 7);

                weight(controls, x);

                add(item, controls);

                add(content, item);

                gap(content, 10);
            }

            if (found == 0) {

                add(content, text(
                        query.isEmpty()
                        ? "Пока нет легенд.\nСохрани первый псевдоним!"
                        : "Ничего не найдено.",
                        17, GRAY
                ));
            }
        };

        dj.setOnClickListener(v -> {

            category[0] = 0;

            render[0].run();
        });

        artists.setOnClickListener(v -> {

            category[0] = 1;

            render[0].run();
        });

        search.addTextChangedListener(new TextWatcher() {

            public void beforeTextChanged(
                    CharSequence s, int a, int b, int c
            ) {}

            public void onTextChanged(
                    CharSequence s, int a, int b, int c
            ) {}

            public void afterTextChanged(Editable e) {

                render[0].run();
            }
        });

        render[0].run();

        d.setContentView(root);

        d.show();

        if (d.getWindow() != null) {

            d.getWindow().setLayout(-1, -1);

            d.getWindow().setSoftInputMode(
                    WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE
            );
        }
    }

    private void save() {

        prefs.edit()
                .putInt("mode", mode)
                .putBoolean("adult", adult)
                .putLong("count", count)
                .putString("name", currentName)
                .putString("word", currentWord)
                .putString(
                        "custom_name",
                        input.getText().toString()
                )
                .apply();
    }

    @Override
    protected void onPause() {

        super.onPause();

        save();
    }

    private class WaveView extends View {

        private final Paint paint =
                new Paint(Paint.ANTI_ALIAS_FLAG);

        private final float[] bars = new float[39];

        WaveView(Context context) {

            super(context);

            regenerate();
        }

        void regenerate() {

            for (int i = 0; i < bars.length; i++) {

                bars[i] = 0.15f + random.nextFloat() * 0.85f;
            }

            invalidate();
        }

        @Override
        protected void onDraw(Canvas canvas) {

            super.onDraw(canvas);

            float step = getWidth() / (float)bars.length;

            float center = getHeight() / 2f;

            paint.setStrokeWidth(step * 0.48f);

            paint.setStrokeCap(Paint.Cap.ROUND);

            for (int i = 0; i < bars.length; i++) {

                float x = step * i + step / 2f;

                float height = bars[i] * center * 0.83f;

                paint.setColor(
                        i % 5 == 0
                        ? WHITE
                        : adult ? RED : ORANGE
                );

                canvas.drawLine(
                        x, center - height,
                        x, center + height,
                        paint
                );
            }
        }
    }

    private class BarcodeView extends View {

        private final Paint paint = new Paint();

        BarcodeView(Context context) {

            super(context);

            paint.setColor(WHITE);
        }

        @Override
        protected void onDraw(Canvas canvas) {

            super.onDraw(canvas);

            Random r = new Random(483311);

            float x = 0;

            while (x < getWidth()) {

                float w = dp(1 + r.nextInt(3));

                canvas.drawRect(
                        x, 0,
                        x + w, getHeight(),
                        paint
                );

                x += w + dp(1 + r.nextInt(3));
            }
        }
    }
}

public class MainActivity extends Activity {

    private final Random random = new Random();

    private SharedPreferences prefs;

    private int mode = 0;
    private boolean adult = false;
    private long count = 0;

    private String result = "";
    private String currentName = "";
    private String currentWord = "";

    private final int BG = Color.rgb(246,241,226);
    private final int BLACK = Color.rgb(19,19,19);
    private final int ORANGE = Color.rgb(255,91,18);
    private final int RED = Color.rgb(218,44,24);
    private final int GRAY = Color.rgb(105,102,96);
    private final int LIGHT = Color.rgb(227,221,207);
    private final int WHITE = Color.rgb(255,250,235);

    private LinearLayout columns, left, right, inputBox;

    private TextView djButton, artistButton, nameView;
    private TextView wordView, numberView, favoriteButton;
    private TextView hallButton, counter, generateButton;
    private TextView liveView, databaseView;

    private EditText input;

    private Switch adultSwitch;

    private WaveView wave;

    private final String[] names = (
        "Ваня Иван Ванёк Ванюша Иванушка " +
        "Борис Боря Борян Борька Борислав " +
        "Миша Михаил Мишаня Мишка Михалыч " +
        "Андрей Андрюха Андрюша Андрон " +
        "Максим Макс Максик Максон Максимыч " +
        "Дмитрий Дима Димон Димас Димыч " +
        "Александр Саша Саня Санёк Санёчек " +
        "Алексей Лёша Лёха Лёшка Алекс " +
        "Сергей Серёга Серый Сергунька Серёжа " +
        "Владимир Вова Вован Володя Вовчик " +
        "Владислав Влад Владик Владос " +
        "Олег Олежка Олежа Олежек " +
        "Валерий Валера Валерон Валерьян " +
        "Виталий Виталик Виталя Витёк " +
        "Виктор Витя Витюша Викторыч " +
        "Артём Тёма Артёмка Артемий " +
        "Антон Антоха Антошка Антонио " +
        "Евгений Женя Жека Женька Женёк " +
        "Егор Егорка Егорий Егорушка " +
        "Кирилл Кирюха Киря Кирюша " +
        "Денис Дениска Дэн Денчик " +
        "Николай Коля Колян Николаша " +
        "Павел Паша Пашка Пашок Павлик " +
        "Пётр Петя Петька Петруха " +
        "Роман Рома Ромыч Ромка Ромарио " +
        "Тимофей Тима Тимоха Тимур " +
        "Руслан Русик Руся Рустам " +
        "Константин Костя Костян Костик " +
        "Григорий Гриша Гриня Григорич " +
        "Георгий Гоша Жора Жорик " +
        "Игорь Игорёк Игорян Игорюха " +
        "Илья Илюха Илюша Илюшка " +
        "Никита Никитос Никитка Никитич " +
        "Василий Вася Васёк Василич " +
        "Валентин Валя Валентос " +
        "Леонид Лёня Леон Леонидыч " +
        "Геннадий Гена Генчик Генка " +
        "Анатолий Толя Толик Толян " +
        "Фёдор Федя Федос Федот " +
        "Семён Сёма Семёныч Сёмка " +
        "Ярослав Ярик Слава Славик " +
        "Арсений Сеня Арсен Аркадий " +
        "Артур Артурчик Аркаша Аркадич " +
        "Матвей Матюха Марк Марик " +
        "Даниил Даня Данёк Данила Данил " +
        "Давид Кирюха Герман Глеб " +
        "Захар Мирон Савелий Степан Стёпа " +
        "Юрий Юра Юрик Юрец Яша Яков " +
        "Эдуард Эдик Эдгар Альберт Альбик " +
        "Вениамин Веня Вадим Вадик Вадос " +
        "Богдан Бодя Назар Платон Родион " +
        "Дед Батя Дядя Борисыч Петрович " +
        "Михалыч Иваныч Палыч Кузьмич " +
        "Семёныч Сергеич Николаич Валерыч " +
        "Кузя Кузьма Прохор Иннокентий " +
        "Кеша Афанасий Филипп Филя Тихон " +
        "Мария Маша Машенька Маруся " +
        "Анна Аня Анюта Анютка Анечка " +
        "Екатерина Катя Катюха Катюша " +
        "Наталья Наташа Натаха Натали " +
        "Ольга Оля Олечка Олюшка " +
        "Татьяна Таня Танюха Танечка " +
        "Елена Лена Леночка Ленок " +
        "Дарья Даша Дашка Дашуля " +
        "Анастасия Настя Настюха Настёна " +
        "Юлия Юля Юлька Юлечка " +
        "Виктория Вика Викуля Витория " +
        "Кристина Крис Кристинка " +
        "Алина Алиса Алёна Алёнка " +
        "Ирина Ира Ирка Иришка " +
        "Светлана Света Светка Светочка " +
        "Вероника Ника Вероничка " +
        "Полина Поля Полинка " +
        "Ксения Ксюша Ксюха Ксюшка " +
        "София Соня Сонечка " +
        "Елизавета Лиза Лизка Лизонька " +
        "Марина Маринка Мариша " +
        "Надежда Надя Надюха " +
        "Валентина Валюшка Валечка " +
        "Людмила Люда Люся Людочка " +
        "Лариса Лара Лариска " +
        "Галина Галя Галочка Галина " +
        "Вера Верочка Любовь Люба Любаша " +
        "Диана Карина Каролина Арина " +
        "Евгения Жанна Жанночка Элина " +
        "Милана Милена Мила Эмилия " +
        "Оксана Зина Зинаида Тамара " +
        "Рита Маргарита Кира Яна Яночка " +
        "Алла Лилия Лиля Инга Инна " +
        "Антонина Тоня Ангелина Лина " +
        "Любава Зоя Рая Раиса " +
        "Глаша Дуня Нюра Фрося " +
        "Клавдия Клава Людка Зинка " +
        "Галинка Люська Марфа Аграфена " +
        "Беляк Смагина"
    ).split("\\s+");

    private final String[] insults = (
        "Хуеплёт Хуеглот Хуесос Хуила " +
        "Хуепутало Хуеверт Хуепровод " +
        "Хуесборник Хуевина Хуевод " +
        "Хуепад Хуевоз Хуемёт Хуепляс " +
        "Хуевик Хуедум Хуебес Хуебот " +
        "Хуеприёмник Хуекрут Хуевозка " +
        "Хуедвигатель Хуеплётка Хуерга " +
        "Мудак Мудила Мудило Мудозвон " +
        "Мудень Мудилас Мудачок Мудиластик " +
        "Мудогенератор Мудозавр Мудометр " +
        "Мудотень Мудобвон Мудописец " +
        "Долбоёб Долбоёбина Долбоящер " +
        "Долбозавр Долбоклюй Долбанат " +
        "Дебил Дебилоид Дебилушка " +
        "Еблан Еблантий Ебланоид Ебантяй " +
        "Ебучка Ебанат Ебанашка Ебалда " +
        "Ебанистика Ебатор Ебальник " +
        "Ебобо Ебобус Ебучесть Ебань " +
        "Ебометр Ебазавр Ебендя " +
        "Ебучник Ебоклюй Ебанина " +
        "Ебашер Ебашило Ебасос " +
        "Пиздец Пиздюк Пиздюлина Пиздобол " +
        "Пиздострадалец Пиздорама Пиздос " +
        "Пиздобрат Пиздотряс Пиздозвон " +
        "Пиздёж Пиздюган Пиздюль " +
        "Пиздометр Пиздолёт Пиздопад " +
        "Пиздобратия Пиздозавр Пиздёныш " +
        "Пиздатор Пиздокрыл Пиздоблюд " +
        "Пиздокрут Пиздолетчик Пиздодел " +
        "Пиздосина Пиздопровод Пиздоблиз " +
        "Пиздосборник Пиздопатия " +
        "Блядь Блядиада Блядун Блядина " +
        "Блядство Блядота Блямба " +
        "Блядоход Блядомёт Блядунчик " +
        "Блядогенератор Блядозавр " +
        "Блядовоз Блядометр Блядослов " +
        "Блядюшник Бляха Блямбец " +
        "Залупа Залупатор Залупень " +
        "Залупоид Залупас Залупыч " +
        "Залупометр Залупозавр Залупон " +
        "Залупер Залупин Залупок " +
        "Залуповоз Залупотека " +
        "Гондон Гондонище Гондольер " +
        "Говно Говнюк Говнючок Говнище " +
        "Говнокомбайн Говновоз Говномёт " +
        "Говнодав Говнобак Говнокрут " +
        "Говноед Говнарь Говняшкин " +
        "Говнопровод Говнонасос Говнокрыл " +
        "Говнозавр Говнофил Говномес " +
        "Говногеддон Говнолёт Говношлёп " +
        "Говноход Говноуловитель " +
        "Жопа Жопошник Жопогрыз Жопорук " +
        "Жопник Жопотряс Жополиз Жопоид " +
        "Жопомер Жопастик Жопозавр " +
        "Срань Срака Сруль Срач Срачельник " +
        "Засранец Засранка Обосранец " +
        "Пердун Пердёж Пердило Пердак " +
        "Пук Пукатель Пукозавр Пердолёт " +
        "Ссыкло Ссыкун Ссанина Ссыкатор " +
        "Дерьмо Дерьмовая Дерьмозавр " +
        "Уёбок Уёбище Проёб Подъёб " +
        "Разъёб Раздолбай Проебальщик " +
        "Наебалово Заебалово Заебись " +
        "Отъебись Охуеватор Похуист " +
        "Похуизм Нахлебник Нахрен " +
        "Придурок Балбес Остолоп Олух " +
        "Чмошник Чмо Упырь Чертило " +
        "Ублюдок Скотина Сволочь Поганец " +
        "Кретин Идиот Придурь Тупица " +
        "Баран Кабан Вафлёр Оболтус " +
        "Сучара Сучонок Сука Сучка " +
        "Гнида Тварь Паразит Падла " +
        "Задрот Дрочила Дрочун Дрочер " +
        "Дрочезавр Дрочильня Пиписька " +
        "Яйцеголовый Кретиноид Дуролом"
    ).split("\\s+");

    private final String[] badPrefixes = (
        "Хуе Пиздо Говно Залупо Жопо " +
        "Блядо Мудо Ебло Срако Пердо"
    ).split("\\s+");

    private final String[] badRoots = (
        "генератор комбайн завод пароход " +
        "провод насос усилитель уловитель " +
        "завр мобилист эксперт метр " +
        "навигатор космонавт водитель " +
        "секретарь начальник инженер " +
        "директор контролёр президент " +
        "магнат миллионер программист " +
        "дизайнер аналитик оператор " +
        "пылесос двигатель механизм " +
        "счётчик приёмник агрегат " +
        "магнит трактор бульдозер " +
        "каток самосвал цех " +
        "вокалист музыкант артист " +
        "рэпер продюсер танцор " +
        "фестиваль дискотека заводчик " +
        "планетянин терминатор"
    ).split("\\s+");

    private final ArrayList<String> adultWords =
            new ArrayList<>();

    private final ArrayList<String> recent =
            new ArrayList<>();

    @Override
    protected void onCreate(Bundle state) {

        super.onCreate(state);

        prefs = getSharedPreferences(
                "dj_pizdos_settings", MODE_PRIVATE
        );

        mode = prefs.getInt("mode", 0);
        adult = prefs.getBoolean("adult", false);
        count = prefs.getLong("count", 0);
        currentName = prefs.getString("name", "");
        currentWord = prefs.getString("word", "");

        LinkedHashSet<String> bad =
                new LinkedHashSet<>(Arrays.asList(insults));

        for (String prefix : badPrefixes) {
            for (String root : badRoots) {
                bad.add(prefix + root);
            }
        }

        adultWords.addAll(bad);

        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);

        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR |
                View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR
        );

        buildInterface();

        if (currentWord.isEmpty()) {
            generate();
        } else {
            result = currentName + " " + currentWord;
            refresh();
        }
    }

    private int dp(int n) {
        return Math.round(
                n * getResources().getDisplayMetrics().density
        );
    }

    private LinearLayout layout(boolean horizontal) {

        LinearLayout l = new LinearLayout(this);

        l.setOrientation(
                horizontal
                ? LinearLayout.HORIZONTAL
                : LinearLayout.VERTICAL
        );

        return l;
    }

    private void add(LinearLayout parent, View v) {

        parent.addView(v, new LinearLayout.LayoutParams(
                -1, -2
        ));
    }

    private void weight(LinearLayout parent, View v) {

        parent.addView(v, new LinearLayout.LayoutParams(
                0, -2, 1f
        ));
    }

    private void gap(LinearLayout parent, int size) {

        View v = new View(this);

        boolean row =
                parent.getOrientation() == LinearLayout.HORIZONTAL;

        parent.addView(v, new LinearLayout.LayoutParams(
                row ? dp(size) : 1,
                row ? 1 : dp(size)
        ));
    }

    private GradientDrawable shape(int color, int radius) {

        GradientDrawable d = new GradientDrawable();

        d.setColor(color);
        d.setCornerRadius(dp(radius));

        return d;
    }

    private TextView text(String s, int size, int color) {

        TextView t = new TextView(this);

        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setTypeface(Typeface.DEFAULT_BOLD);
        t.setIncludeFontPadding(false);

        return t;
    }

    private TextView button(
            String title, int background, int foreground
    ) {

        TextView t = text(title, 15, foreground);

        t.setGravity(Gravity.CENTER);
        t.setMinHeight(dp(54));
        t.setPadding(dp(8), dp(12), dp(8), dp(12));

        paintButton(t, background, foreground);

        return t;
    }

    private void paintButton(TextView t, int bg, int fg) {

        t.setTextColor(fg);

        t.setBackground(new RippleDrawable(
                ColorStateList.valueOf(0x30000000),
                shape(bg, 12),
                null
        ));
    }

    private void buildInterface() {

        ScrollView scroll = new ScrollView(this);

        scroll.setBackgroundColor(BG);
        scroll.setFillViewport(true);
        scroll.setVerticalScrollBarEnabled(false);

        if (Build.VERSION.SDK_INT >= 30) {

            getWindow().setDecorFitsSystemWindows(false);

            scroll.setOnApplyWindowInsetsListener((v, insets) -> {

                android.graphics.Insets i = insets.getInsets(
                        WindowInsets.Type.systemBars()
                        | WindowInsets.Type.displayCutout()
                        | WindowInsets.Type.ime()
                );

                v.setPadding(i.left, i.top, i.right, i.bottom);

                return insets;
            });
        }

        LinearLayout root = layout(false);

        root.setPadding(dp(20), dp(22), dp(20), dp(20));

        scroll.addView(root);

        setContentView(scroll);

        LinearLayout top = layout(true);

        weight(top, text("CARSGOONER PROD.", 12, BLACK));

        TextView version = text("VOL. 01", 12, BLACK);

        version.setGravity(Gravity.END);

        weight(top, version);

        add(root, top);

        gap(root, 15);

        columns = layout(false);

        left = layout(false);
        right = layout(false);

        columns.addView(left);
        columns.addView(right);

        add(root, columns);

        TextView logo = text("DJ", 42, ORANGE);

        logo.setTypeface(
                Typeface.create("sans-serif-black", Typeface.BOLD)
        );

        add(left, logo);

        TextView title = text("ПИЗДОС.", 52, BLACK);

        title.setTypeface(
                Typeface.create("sans-serif-black", Typeface.BOLD)
        );

        title.setLetterSpacing(-0.05f);

        add(left, title);

        gap(left, 5);

        add(left, text(
                "Талант — дело второстепенное.",
                14, GRAY
        ));

        gap(left, 22);

        LinearLayout tabs = layout(true);

        djButton = button("♫  DJ", BLACK, WHITE);

        artistButton = button("★  АРТИСТ", LIGHT, BLACK);

        weight(tabs, djButton);

        gap(tabs, 8);

        weight(tabs, artistButton);

        add(left, tabs);

        djButton.setOnClickListener(v -> selectMode(0));

        artistButton.setOnClickListener(v -> selectMode(1));

        inputBox = layout(false);

        gap(inputBox, 18);

        add(inputBox, text("ИМЯ АРТИСТА", 12, BLACK));

        gap(inputBox, 7);

        LinearLayout inputRow = layout(true);

        input = new EditText(this);

        input.setHint("Введите имя");
        input.setHintTextColor(GRAY);
        input.setTextColor(BLACK);
        input.setTextSize(17);
        input.setSingleLine(true);
        input.setBackground(shape(WHITE, 12));
        input.setPadding(dp(14), 0, dp(10), 0);
        input.setMinHeight(dp(54));

        input.setFilters(new InputFilter[]{
                new InputFilter.LengthFilter(45)
        });

        input.setInputType(
                InputType.TYPE_CLASS_TEXT |
                InputType.TYPE_TEXT_FLAG_CAP_WORDS
        );

        input.setImeOptions(EditorInfo.IME_ACTION_DONE);

        input.setText(prefs.getString("custom_name", ""));

        input.setOnEditorActionListener((v, action, event) -> {

            if (action == EditorInfo.IME_ACTION_DONE) {
                generate();
                return true;
            }

            return false;
        });

        weight(inputRow, input);

        gap(inputRow, 7);

        TextView clear = button("×", LIGHT, BLACK);

        clear.setTextSize(25);

        inputRow.addView(clear,
                new LinearLayout.LayoutParams(dp(54), dp(54))
        );

        clear.setOnClickListener(v -> {
            input.setText("");
            save();
        });

        add(inputBox, inputRow);

        gap(inputBox, 7);

        add(inputBox, text(
                "Пустое поле — случайное имя.",
                12, GRAY
        ));

        add(left, inputBox);

        gap(left, 18);

        LinearLayout card = layout(false);

        card.setBackground(shape(BLACK, 20));

        card.setPadding(dp(18), dp(18), dp(18), dp(18));

        LinearLayout cardTop = layout(true);

        liveView = text("●  LIVE", 13, ORANGE);

        numberView = text("№ 00001", 13, WHITE);

        numberView.setGravity(Gravity.END);

        weight(cardTop, liveView);
        weight(cardTop, numberView);

        add(card, cardTop);

        gap(card, 17);

        wave = new WaveView(this);

        card.addView(wave,
                new LinearLayout.LayoutParams(-1, dp(42))
        );

        gap(card, 15);

        nameView = text("DJ", 34, WHITE);

        nameView.setGravity(Gravity.CENTER);
        nameView.setTypeface(
                Typeface.create("sans-serif-black", Typeface.BOLD)
        );

        add(card, nameView);

        gap(card, 4);

        wordView = text("ЧЕРЕШНЯ", 38, ORANGE);

        wordView.setGravity(Gravity.CENTER);

        wordView.setTypeface(
                Typeface.create("sans-serif-black", Typeface.BOLD)
        );

        wordView.setLetterSpacing(-0.025f);
        wordView.setTextIsSelectable(true);

        add(card, wordView);

        gap(card, 22);

        View divider = new View(this);

        divider.setBackgroundColor(0xFF494949);

        card.addView(divider,
                new LinearLayout.LayoutParams(-1, dp(1))
        );

        gap(card, 12);

        LinearLayout bottom = layout(true);

        bottom.setGravity(Gravity.CENTER_VERTICAL);

        BarcodeView barcode = new BarcodeView(this);

        bottom.addView(barcode,
                new LinearLayout.LayoutParams(0, dp(34), 1f)
        );

        favoriteButton = button("♡", BLACK, WHITE);

        favoriteButton.setTextSize(29);

        favoriteButton.setOnClickListener(v -> favorite());

        bottom.addView(favoriteButton,
                new LinearLayout.LayoutParams(dp(60), dp(54))
        );

        add(card, bottom);

        add(right, card);

        gap(right, 13);

        generateButton = button(
                "СГЕНЕРИРОВАТЬ  ↗", ORANGE, BLACK
        );

        generateButton.setTextSize(18);
        generateButton.setMinHeight(dp(68));

        generateButton.setOnClickListener(v -> generate());

        add(right, generateButton);

        gap(right, 10);

        LinearLayout actions = layout(true);

        TextView copy = button("КОПИРОВАТЬ", LIGHT, BLACK);

        TextView share = button("ПОДЕЛИТЬСЯ", LIGHT, BLACK);

        copy.setOnClickListener(v -> copy(result));

        share.setOnClickListener(v -> share(result));

        weight(actions, copy);

        gap(actions, 8);

        weight(actions, share);

        add(right, actions);

        gap(right, 14);

        hallButton = button("♡  ЗАЛ СЛАВЫ", BLACK, WHITE);

        hallButton.setOnClickListener(v -> showHall());

        add(right, hallButton);

        gap(root, 20);

        counter = text("", 14, BLACK);

        databaseView = text("", 12, GRAY);

        add(root, counter);

        gap(root, 5);

        add(root, databaseView);

        gap(root, 18);

        View line = new View(this);

        line.setBackgroundColor(0xFFCEC7B7);

        root.addView(line,
                new LinearLayout.LayoutParams(-1, dp(1))
        );

        gap(root, 13);

        adultSwitch = new Switch(this);

        adultSwitch.setText("🔥 Состоявшийся артист");
        adultSwitch.setTextColor(BLACK);
        adultSwitch.setTextSize(16);
        adultSwitch.setTypeface(Typeface.DEFAULT_BOLD);
        adultSwitch.setChecked(adult);
        adultSwitch.setMinHeight(dp(55));

        adultSwitch.setOnCheckedChangeListener((v, checked) -> {

            adult = checked;

            generate();
        });

        add(root, adultSwitch);

        gap(root, 20);

        TextView footer = text(
                "CARSGOONER PROD.  /  DJ ПИЗДОС 1.0",
                11, GRAY
        );

        footer.setGravity(Gravity.CENTER);

        add(root, footer);

        scroll.addOnLayoutChangeListener(
                (v,l,t,r,b,ol,ot,or,ob) -> {

                    if (r - l != or - ol) {
                        applyLayout(r - l);
                    }
                }
        );

        applyLayout(
                getResources().getDisplayMetrics().widthPixels
        );
    }

    private void applyLayout(int width) {

        boolean wide = width >= dp(600);

        columns.setOrientation(
                wide ? LinearLayout.HORIZONTAL
                : LinearLayout.VERTICAL
        );

        LinearLayout.LayoutParams lp =
                new LinearLayout.LayoutParams(
                        wide ? 0 : -1,
                        -2,
                        wide ? 0.42f : 0f
                );

        LinearLayout.LayoutParams rp =
                new LinearLayout.LayoutParams(
                        wide ? 0 : -1,
                        -2,
                        wide ? 0.58f : 0f
                );

        if (wide) {

            lp.rightMargin = dp(25);

        } else {

            lp.bottomMargin = dp(2);
        }

        left.setLayoutParams(lp);

        right.setLayoutParams(rp);
    }

    private void selectMode(int next) {

        if (mode == next) return;

        mode = next;

        generate();
    }

    private String randomAdultWord() {

        if (random.nextInt(100) < 75) {
            return insults[random.nextInt(insults.length)];
        }

        return adultWords.get(
                random.nextInt(adultWords.size())
        );
    }

    private void generate() {

        String custom = input.getText().toString().trim();

        if (mode == 0) {

            currentName = "DJ";

        } else if (!custom.isEmpty()) {

            currentName = custom;

        } else {

            currentName = names[random.nextInt(names.length)];
        }

        String next = "";

        for (int i = 0; i < 60; i++) {

            if (adult && random.nextInt(100) < 70) {

                next = randomAdultWord();

            } else {

                next = WordDatabase.randomWord();
            }

            if (!recent.contains(next)
                    && !next.equals(currentWord)) {
                break;
            }
        }

        currentWord = next;

        recent.add(next);

        if (recent.size() > 70) {
            recent.remove(0);
        }

        result = currentName + " " + currentWord;

        count++;

        save();

        refresh();

        hideKeyboard();

        animateResult();

        vibrate();
    }

    private void refresh() {

        int accent = adult ? RED : ORANGE;

        inputBox.setVisibility(
                mode == 1 ? View.VISIBLE : View.GONE
        );

        paintButton(
                djButton,
                mode == 0 ? BLACK : LIGHT,
                mode == 0 ? WHITE : BLACK
        );

        paintButton(
                artistButton,
                mode == 1 ? BLACK : LIGHT,
                mode == 1 ? WHITE : BLACK
        );

        paintButton(
                generateButton,
                accent,
                adult ? WHITE : BLACK
        );

        nameView.setText(
                currentName.toUpperCase(Locale.ROOT)
        );

        wordView.setText(
                currentWord.toUpperCase(Locale.ROOT)
        );

        int len = currentWord.length();

        wordView.setTextSize(
                len <= 8 ? 39 :
                len <= 11 ? 32 :
                len <= 15 ? 25 :
                len <= 20 ? 20 : 17
        );

        nameView.setTextSize(
                currentName.length() > 15 ? 21 : 33
        );

        wordView.setTextColor(
                adult ? Color.rgb(255,85,65) : ORANGE
        );

        liveView.setText(
                adult ? "●  EXPLICIT" : "●  LIVE"
        );

        liveView.setTextColor(
                adult ? Color.rgb(255,85,65) : ORANGE
        );

        numberView.setText(
                String.format(Locale.ROOT, "№ %05d", count)
        );

        counter.setText("Создано легенд: " + count);

        databaseView.setText(
                "Слов в базе: " +
                (WordDatabase.size() +
                (adult ? adultWords.size() : 0))
        );

        adultSwitch.setTextColor(adult ? RED : BLACK);

        adultSwitch.setThumbTintList(
                ColorStateList.valueOf(
                        adult ? RED : GRAY
                )
        );

        adultSwitch.setTrackTintList(
                ColorStateList.valueOf(
                        adult ? 0x66DD3322 : 0x45000000
                )
        );

        wave.regenerate();

        updateFavorites();
    }

    private void animateResult() {

        wordView.animate().cancel();

        wordView.setScaleX(0.78f);
        wordView.setScaleY(0.78f);
        wordView.setAlpha(0f);

        wordView.animate()
                .scaleX(1f)
                .scaleY(1f)
                .alpha(1f)
                .setDuration(300)
                .setInterpolator(
                        new android.view.animation.OvershootInterpolator()
                )
                .start();

        nameView.setAlpha(0.3f);

        nameView.animate()
                .alpha(1f)
                .setDuration(220)
                .start();
    }

    private void vibrate() {

        try {

            Vibrator vibrator =
                    (Vibrator)getSystemService(VIBRATOR_SERVICE);

            if (vibrator != null && vibrator.hasVibrator()) {

                vibrator.vibrate(
                        VibrationEffect.createOneShot(
                                25,
                                VibrationEffect.DEFAULT_AMPLITUDE
                        )
                );
            }

        } catch (Exception ignored) {
        }
    }

    private void hideKeyboard() {

        InputMethodManager manager =
                (InputMethodManager)getSystemService(
                        INPUT_METHOD_SERVICE
                );

        if (manager != null) {

            manager.hideSoftInputFromWindow(
                    input.getWindowToken(), 0
            );
        }

        input.clearFocus();
    }

    private void copy(String s) {

        ClipboardManager clipboard =
                (ClipboardManager)getSystemService(
                        CLIPBOARD_SERVICE
                );

        if (clipboard != null) {

            clipboard.setPrimaryClip(
                    ClipData.newPlainText("DJ ПИЗДОС", s)
            );

            toast("Скопировано: " + s);
        }
    }

    private void share(String s) {

        Intent intent = new Intent(Intent.ACTION_SEND);

        intent.setType("text/plain");

        intent.putExtra(
                Intent.EXTRA_TEXT,
                s + "\n\nDJ ПИЗДОС\nCARSGOONER PROD."
        );

        startActivity(
                Intent.createChooser(intent, "Поделиться")
        );
    }

    private void toast(String s) {

        Toast.makeText(
                this, s, Toast.LENGTH_SHORT
        ).show();
    }

    private ArrayList<String> getFavorites(int category) {

        ArrayList<String> list = new ArrayList<>();

        try {

            JSONArray array = new JSONArray(
                    prefs.getString(
                            "favorites_" + category, "[]"
                    )
            );

            for (int i = 0; i < array.length(); i++) {

                list.add(array.getString(i));
            }

        } catch (Exception ignored) {
        }

        return list;
    }

    private void saveFavorites(
            int category, ArrayList<String> list
    ) {

        prefs.edit().putString(
                "favorites_" + category,
                new JSONArray(list).toString()
        ).apply();
    }

    private void favorite() {

        ArrayList<String> list = getFavorites(mode);

        if (list.contains(result)) {

            list.remove(result);

            toast("Удалено из Зала славы");

        } else {

            list.add(0, result);

            toast("Легенда добавлена в Зал славы!");
        }

        saveFavorites(mode, list);

        updateFavorites();

        vibrate();
    }

    private void updateFavorites() {

        boolean saved = getFavorites(mode).contains(result);

        favoriteButton.setText(saved ? "♥" : "♡");

        favoriteButton.setTextColor(saved ? ORANGE : WHITE);

        int total = getFavorites(0).size()
                + getFavorites(1).size();

        hallButton.setText(
                "★  ЗАЛ СЛАВЫ  ·  " + total
        );
    }

    private void showHall() {

        Dialog d = new Dialog(
                this,
                android.R.style.Theme_Material_Light_NoActionBar
        );

        LinearLayout root = layout(false);

        root.setPadding(dp(18), dp(45), dp(18), dp(25));

        root.setBackgroundColor(BG);

        TextView back = button("←  НАЗАД", BLACK, WHITE);

        back.setOnClickListener(v -> d.dismiss());

        add(root, back);

        gap(root, 20);

        add(root, text("ЗАЛ СЛАВЫ.", 35, BLACK));

        gap(root, 8);

        add(root, text(
                "Здесь живут легенды.",
                15, GRAY
        ));

        gap(root, 20);

        LinearLayout tabs = layout(true);

        TextView dj = button("DJ", ORANGE, BLACK);

        TextView artists = button("АРТИСТЫ", LIGHT, BLACK);

        weight(tabs, dj);

        gap(tabs, 8);

        weight(tabs, artists);

        add(root, tabs);

        gap(root, 12);

        EditText search = new EditText(this);

        search.setHint("Поиск по псевдонимам");
        search.setTextColor(BLACK);
        search.setHintTextColor(GRAY);
        search.setSingleLine(true);
        search.setBackground(shape(WHITE, 12));
        search.setPadding(dp(14), dp(15), dp(14), dp(15));

        add(root, search);

        gap(root, 15);

        ScrollView scroll = new ScrollView(this);

        LinearLayout content = layout(false);

        scroll.addView(content);

        root.addView(scroll,
                new LinearLayout.LayoutParams(-1, 0, 1f)
        );

        final int[] category = {mode};

        Runnable[] render = new Runnable[1];

        render[0] = () -> {

            content.removeAllViews();

            int section = category[0];

            paintButton(
                    dj, section == 0 ? ORANGE : LIGHT, BLACK
            );

            paintButton(
                    artists, section == 1 ? ORANGE : LIGHT, BLACK
            );

            dj.setText("DJ · " + getFavorites(0).size());

            artists.setText(
                    "АРТИСТЫ · " + getFavorites(1).size()
            );

            String query = search.getText()
                    .toString()
                    .trim()
                    .toLowerCase(Locale.ROOT);

            ArrayList<String> entries = getFavorites(section);

            int found = 0;

            for (String entry : entries) {

                if (!entry.toLowerCase(Locale.ROOT)
                        .contains(query)) {
                    continue;
                }

                found++;

                LinearLayout item = layout(false);

                item.setBackground(shape(BLACK, 14));

                item.setPadding(
                        dp(15), dp(15), dp(15), dp(15)
                );

                TextView label = text(entry, 21, WHITE);

                label.setTextIsSelectable(true);

                add(item, label);

                gap(item, 12);

                LinearLayout controls = layout(true);

                TextView c = button("КОПИЯ", ORANGE, BLACK);

                TextView s = button("↗", LIGHT, BLACK);

                TextView x = button("×", RED, WHITE);

                x.setTextSize(22);

                c.setOnClickListener(v -> copy(entry));

                s.setOnClickListener(v -> share(entry));

                x.setOnClickListener(v -> {

                    new AlertDialog.Builder(
                            MainActivity.this
                    )
                    .setTitle("Удалить псевдоним?")
                    .setMessage(entry)
                    .setPositiveButton(
                            "Удалить", (dialog, which) -> {

                                ArrayList<String> list =
                                        getFavorites(section);

                                list.remove(entry);

                                saveFavorites(section, list);

                                updateFavorites();

                                render[0].run();
                            }
                    )
                    .setNegativeButton("Отмена", null)
                    .show();
                });

                weight(controls, c);

                gap(controls, 7);

                weight(controls, s);

                gap(controls, 7);

                weight(controls, x);

                add(item, controls);

                add(content, item);

                gap(content, 10);
            }

            if (found == 0) {

                add(content, text(
                        query.isEmpty()
                        ? "Пока нет легенд.\nСохрани первый псевдоним!"
                        : "Ничего не найдено.",
                        17, GRAY
                ));
            }
        };

        dj.setOnClickListener(v -> {

            category[0] = 0;

            render[0].run();
        });

        artists.setOnClickListener(v -> {

            category[0] = 1;

            render[0].run();
        });

        search.addTextChangedListener(new TextWatcher() {

            public void beforeTextChanged(
                    CharSequence s, int a, int b, int c
            ) {}

            public void onTextChanged(
                    CharSequence s, int a, int b, int c
            ) {}

            public void afterTextChanged(Editable e) {

                render[0].run();
            }
        });

        render[0].run();

        d.setContentView(root);

        d.show();

        if (d.getWindow() != null) {

            d.getWindow().setLayout(-1, -1);

            d.getWindow().setSoftInputMode(
                    WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE
            );
        }
    }

    private void save() {

        prefs.edit()
                .putInt("mode", mode)
                .putBoolean("adult", adult)
                .putLong("count", count)
                .putString("name", currentName)
                .putString("word", currentWord)
                .putString(
                        "custom_name",
                        input.getText().toString()
                )
                .apply();
    }

    @Override
    protected void onPause() {

        super.onPause();

        save();
    }

    private class WaveView extends View {

        private final Paint paint =
                new Paint(Paint.ANTI_ALIAS_FLAG);

        private final float[] bars = new float[39];

        WaveView(Context context) {

            super(context);

            regenerate();
        }

        void regenerate() {

            for (int i = 0; i < bars.length; i++) {

                bars[i] = 0.15f + random.nextFloat() * 0.85f;
            }

            invalidate();
        }

        @Override
        protected void onDraw(Canvas canvas) {

            super.onDraw(canvas);

            float step = getWidth() / (float)bars.length;

            float center = getHeight() / 2f;

            paint.setStrokeWidth(step * 0.48f);

            paint.setStrokeCap(Paint.Cap.ROUND);

            for (int i = 0; i < bars.length; i++) {

                float x = step * i + step / 2f;

                float height = bars[i] * center * 0.83f;

                paint.setColor(
                        i % 5 == 0
                        ? WHITE
                        : adult ? RED : ORANGE
                );

                canvas.drawLine(
                        x, center - height,
                        x, center + height,
                        paint
                );
            }
        }
    }

    private class BarcodeView extends View {

        private final Paint paint = new Paint();

        BarcodeView(Context context) {

            super(context);

            paint.setColor(WHITE);
        }

        @Override
        protected void onDraw(Canvas canvas) {

            super.onDraw(canvas);

            Random r = new Random(483311);

            float x = 0;

            while (x < getWidth()) {

                float w = dp(1 + r.nextInt(3));

                canvas.drawRect(
                        x, 0,
                        x + w, getHeight(),
                        paint
                );

                x += w + dp(1 + r.nextInt(3));
            }
        }
    }
}
