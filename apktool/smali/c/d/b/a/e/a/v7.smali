.class public final Lc/d/b/a/e/a/v7;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/f8;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/f8<",
        "Lc/d/b/a/e/a/ir;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;Ljava/util/Map;)V
    .locals 0

    check-cast p1, Lc/d/b/a/e/a/ir;

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->l0()Lc/d/b/a/e/a/sm2;

    move-result-object p2

    if-eqz p2, :cond_0

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->l0()Lc/d/b/a/e/a/sm2;

    move-result-object p2

    invoke-interface {p2}, Lc/d/b/a/e/a/sm2;->zza()V

    :cond_0
    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->B()Lc/d/b/a/a/v/a/o;

    move-result-object p2

    if-eqz p2, :cond_1

    invoke-virtual {p2}, Lc/d/b/a/a/v/a/o;->a()V

    return-void

    :cond_1
    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->W()Lc/d/b/a/a/v/a/o;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lc/d/b/a/a/v/a/o;->a()V

    return-void

    :cond_2
    const-string p1, "A GMSG tried to close something that wasn\'t an overlay."

    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    return-void
.end method
