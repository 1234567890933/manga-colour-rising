.class public final Lc/d/b/a/e/a/yn0;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/x8;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/x8;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/yn0;->a:Lc/d/b/a/e/a/x8;

    return-void
.end method


# virtual methods
.method public final a(J)V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/xn0;

    const-string v1, "creation"

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/xn0;-><init>(Ljava/lang/String;)V

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    .line 1
    iput-object p1, v0, Lc/d/b/a/e/a/xn0;->a:Ljava/lang/Long;

    const-string p1, "nativeObjectNotCreated"

    .line 2
    iput-object p1, v0, Lc/d/b/a/e/a/xn0;->c:Ljava/lang/String;

    .line 3
    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/yn0;->e(Lc/d/b/a/e/a/xn0;)V

    return-void
.end method

.method public final b(JI)V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/xn0;

    const-string v1, "interstitial"

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/xn0;-><init>(Ljava/lang/String;)V

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    .line 1
    iput-object p1, v0, Lc/d/b/a/e/a/xn0;->a:Ljava/lang/Long;

    const-string p1, "onAdFailedToLoad"

    .line 2
    iput-object p1, v0, Lc/d/b/a/e/a/xn0;->c:Ljava/lang/String;

    .line 3
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    .line 4
    iput-object p1, v0, Lc/d/b/a/e/a/xn0;->d:Ljava/lang/Integer;

    .line 5
    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/yn0;->e(Lc/d/b/a/e/a/xn0;)V

    return-void
.end method

.method public final c(JI)V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/xn0;

    const-string v1, "rewarded"

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/xn0;-><init>(Ljava/lang/String;)V

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    .line 1
    iput-object p1, v0, Lc/d/b/a/e/a/xn0;->a:Ljava/lang/Long;

    const-string p1, "onRewardedAdFailedToLoad"

    .line 2
    iput-object p1, v0, Lc/d/b/a/e/a/xn0;->c:Ljava/lang/String;

    .line 3
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    .line 4
    iput-object p1, v0, Lc/d/b/a/e/a/xn0;->d:Ljava/lang/Integer;

    .line 5
    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/yn0;->e(Lc/d/b/a/e/a/xn0;)V

    return-void
.end method

.method public final d(JI)V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/xn0;

    const-string v1, "rewarded"

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/xn0;-><init>(Ljava/lang/String;)V

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    .line 1
    iput-object p1, v0, Lc/d/b/a/e/a/xn0;->a:Ljava/lang/Long;

    const-string p1, "onRewardedAdFailedToShow"

    .line 2
    iput-object p1, v0, Lc/d/b/a/e/a/xn0;->c:Ljava/lang/String;

    .line 3
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    .line 4
    iput-object p1, v0, Lc/d/b/a/e/a/xn0;->d:Ljava/lang/Integer;

    .line 5
    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/yn0;->e(Lc/d/b/a/e/a/xn0;)V

    return-void
.end method

.method public final e(Lc/d/b/a/e/a/xn0;)V
    .locals 3

    invoke-static {p1}, Lc/d/b/a/e/a/xn0;->a(Lc/d/b/a/e/a/xn0;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    const-string v2, "Dispatching AFMA event on publisher webview: "

    if-eqz v1, :cond_0

    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/String;

    invoke-direct {v0, v2}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-static {v0}, Lb/v/c;->w0(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/yn0;->a:Lc/d/b/a/e/a/x8;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/x8;->t(Ljava/lang/String;)V

    return-void
.end method
