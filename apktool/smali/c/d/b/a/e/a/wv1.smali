.class public final Lc/d/b/a/e/a/wv1;
.super Lc/d/b/a/e/a/cu1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/cu1<",
        "Lc/d/b/a/e/a/st1;",
        "Lc/d/b/a/e/a/d12;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 0

    invoke-direct {p0, p1}, Lc/d/b/a/e/a/cu1;-><init>(Ljava/lang/Class;)V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Lc/d/b/a/e/a/d12;

    invoke-virtual {p1}, Lc/d/b/a/e/a/d12;->w()Lc/d/b/a/e/a/f12;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/e/a/f12;->v()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/e/a/gu1;->a(Ljava/lang/String;)Lc/d/b/a/e/a/fu1;

    move-result-object v0

    invoke-interface {v0}, Lc/d/b/a/e/a/fu1;->a()Lc/d/b/a/e/a/st1;

    move-result-object v0

    new-instance v1, Lc/d/b/a/e/a/vv1;

    invoke-virtual {p1}, Lc/d/b/a/e/a/d12;->w()Lc/d/b/a/e/a/f12;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/f12;->w()Lc/d/b/a/e/a/j02;

    move-result-object p1

    invoke-direct {v1, p1, v0}, Lc/d/b/a/e/a/vv1;-><init>(Lc/d/b/a/e/a/j02;Lc/d/b/a/e/a/st1;)V

    return-object v1
.end method
