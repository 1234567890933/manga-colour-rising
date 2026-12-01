.class public final synthetic Lc/d/b/a/e/a/h91;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/i91;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/i91;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/h91;->a:Lc/d/b/a/e/a/i91;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/h91;->a:Lc/d/b/a/e/a/i91;

    check-cast p1, Ljava/lang/Throwable;

    .line 1
    new-instance p1, Lc/d/b/a/e/a/j91;

    iget-object v0, v0, Lc/d/b/a/e/a/i91;->b:Ljava/lang/String;

    invoke-direct {p1, v0}, Lc/d/b/a/e/a/j91;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
