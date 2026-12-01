.class public final synthetic Lc/d/b/a/e/a/dh0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/ct1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ct1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/dh0;->a:Lc/d/b/a/e/a/ct1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/dh0;->a:Lc/d/b/a/e/a/ct1;

    check-cast p1, Lc/d/b/a/e/a/ir;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->f()Lc/d/b/a/e/a/es;

    move-result-object p1

    if-eqz p1, :cond_0

    return-object v0

    :cond_0
    new-instance p1, Lc/d/b/a/e/a/yy0;

    const/4 v0, 0x1

    const-string v1, "Retrieve video view in instream ad response failed."

    invoke-direct {p1, v0, v1}, Lc/d/b/a/e/a/yy0;-><init>(ILjava/lang/String;)V

    throw p1
.end method
