.class public final Lc/d/b/a/e/a/wn0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/a52;


# static fields
.field public static final a:Lc/d/b/a/e/a/a52;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/wn0;

    invoke-direct {v0}, Lc/d/b/a/e/a/wn0;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/wn0;->a:Lc/d/b/a/e/a/a52;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(I)Z
    .locals 0

    packed-switch p1, :pswitch_data_0

    const/4 p1, 0x0

    goto :goto_0

    .line 1
    :pswitch_0
    sget-object p1, Lc/d/b/a/e/a/to0;->i:Lc/d/b/a/e/a/to0;

    goto :goto_0

    :pswitch_1
    sget-object p1, Lc/d/b/a/e/a/to0;->h:Lc/d/b/a/e/a/to0;

    goto :goto_0

    :pswitch_2
    sget-object p1, Lc/d/b/a/e/a/to0;->g:Lc/d/b/a/e/a/to0;

    goto :goto_0

    :pswitch_3
    sget-object p1, Lc/d/b/a/e/a/to0;->f:Lc/d/b/a/e/a/to0;

    goto :goto_0

    :pswitch_4
    sget-object p1, Lc/d/b/a/e/a/to0;->e:Lc/d/b/a/e/a/to0;

    goto :goto_0

    :pswitch_5
    sget-object p1, Lc/d/b/a/e/a/to0;->d:Lc/d/b/a/e/a/to0;

    goto :goto_0

    :pswitch_6
    sget-object p1, Lc/d/b/a/e/a/to0;->c:Lc/d/b/a/e/a/to0;

    :goto_0
    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
