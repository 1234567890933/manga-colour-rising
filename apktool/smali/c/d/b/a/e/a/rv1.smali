.class public final Lc/d/b/a/e/a/rv1;
.super Lc/d/b/a/e/a/cu1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/cu1<",
        "Lc/d/b/a/e/a/st1;",
        "Lc/d/b/a/e/a/y02;",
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
    .locals 0

    check-cast p1, Lc/d/b/a/e/a/y02;

    invoke-virtual {p1}, Lc/d/b/a/e/a/y02;->w()Lc/d/b/a/e/a/a12;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/a12;->v()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/e/a/gu1;->a(Ljava/lang/String;)Lc/d/b/a/e/a/fu1;

    move-result-object p1

    invoke-interface {p1}, Lc/d/b/a/e/a/fu1;->a()Lc/d/b/a/e/a/st1;

    move-result-object p1

    return-object p1
.end method
