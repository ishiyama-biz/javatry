package org.docksidestage.bizfw.basic.buyticket;

// done ishiyama javadocお願いします by jflute (2026/11/20)
/**
 * @author kazuki.ishiyama
 */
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

// #1on1: 複数形の使いどころのお話 (2026/12/04) 
// enumは確かに複数のものを束ねた概念である、一方で、
// 単数のインスタンスを表現するクラスでもある。両方ある。
//
// 定数定義部分はTicketKeysで、
// 普通の単体のクラス表現部分はTicketKeyみたいな感じで、
// 複合の概念でもあると言えそう。
// 
// $Listのときはこんな感じ:
/*
List<TicketKeys> ticketKeys = new ArrayList<>();
for (TicketKeys ticketKey : ticketKeys) {
}
 */
// DBのテーブル名のお話も通じるところあるかも。
// jfluteの観測範囲では、enumで複数形をつけてる現場をほぼ見たことない。
// 思考トレーニングできたというところでOK。
//
public enum TicketKeys {
    OneDayPassport,
    TwoDayPassport,
    FourDayPassport,
    NightOnlyTwoDayPassport,
    ;
}
