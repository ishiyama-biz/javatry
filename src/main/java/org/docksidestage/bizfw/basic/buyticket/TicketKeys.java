package org.docksidestage.bizfw.basic.buyticket;

// TODO ishiyama javadocお願いします by jflute (2026/11/20)
// #1on1: enumの仕組みって？ (2026/11/20)
// $Javaだから、enumはクラスかな？Cとかだと内部的には数値が振られているだけだったような
// この場合の識別子ってどれ？説明の中であった識別子は定数定義の方だけど...
// 現段階の実装では中のnameを識別子として持ち回して引いたり判定したりしている。
// この定数定義って物自体がなんなのか？
/*
class TradTicketKeys {
    public static final TradTicketKeys OneDay = new TradTicketKeys();
    public static final TradTicketKeys TwoDay = new TradTicketKeys();
    {
        TradTicketKeys abc = new TradTicketKeys("oneDay");
        if (new Integer(1) == new Integer(1)) {
            
        }
    }
    private TradTicketKeys() {
    }
}
*/
// $シングルトンみたいな
// そう、まさしくシングルトンっぽい。でもシングルトンではないけど...
// インスタンス限定クラスみたいな感じ。
//
// なので、enumってのはインスタンスの存在そのものが識別子。
// さらに踏み込むと、インスタンスのアドレスが識別子。
// 
// $DBで区分値要素が増えた時、こっちも手動で直すのか？
// DBFluteの話、自動生成しちゃう。CDef.MemberStatusの扱いの話。
public enum TicketKeys {
    OneDayPassport("OneDayPassport"),
    TwoDayPassport("TwoDayPassport"),
    FourDayPassport("FourDayPassport"),
    NightOnlyTwoDayPassport("NightOnlyTwoDayPassport"),
    ;

    public final String name;

    TicketKeys(String name) {
        this.name = name;
    }
}
