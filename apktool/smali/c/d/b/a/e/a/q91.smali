.class public final synthetic Lc/d/b/a/e/a/q91;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/tp1;


# instance fields
.field public final a:Lc/d/b/a/e/a/r91;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/r91;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/q91;->a:Lc/d/b/a/e/a/r91;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/q91;->a:Lc/d/b/a/e/a/r91;

    check-cast p1, Ljava/lang/Exception;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/r91;->a:Lc/d/b/a/e/a/am;

    .line 2
    iget-object v1, v0, Lc/d/b/a/e/a/am;->e:Landroid/content/Context;

    iget-object v0, v0, Lc/d/b/a/e/a/am;->f:Lc/d/b/a/e/a/tm;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/ih;->c(Landroid/content/Context;Lc/d/b/a/e/a/tm;)Lc/d/b/a/e/a/kh;

    move-result-object v0

    const-string v1, "AttestationTokenSignal"

    invoke-interface {v0, p1, v1}, Lc/d/b/a/e/a/kh;->a(Ljava/lang/Throwable;Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1
.end method
