.class public final synthetic Lc/d/b/a/e/a/ra;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/nb;

.field public final c:Lc/d/b/a/e/a/mb;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/nb;Lc/d/b/a/e/a/mb;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ra;->b:Lc/d/b/a/e/a/nb;

    iput-object p2, p0, Lc/d/b/a/e/a/ra;->c:Lc/d/b/a/e/a/mb;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    iget-object v0, p0, Lc/d/b/a/e/a/ra;->b:Lc/d/b/a/e/a/nb;

    iget-object v1, p0, Lc/d/b/a/e/a/ra;->c:Lc/d/b/a/e/a/mb;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :try_start_0
    iget-object v2, v0, Lc/d/b/a/e/a/nb;->b:Landroid/content/Context;

    iget-object v3, v0, Lc/d/b/a/e/a/nb;->d:Lc/d/b/a/e/a/tm;

    new-instance v4, Lc/d/b/a/e/a/pa;

    invoke-direct {v4, v2, v3}, Lc/d/b/a/e/a/pa;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/tm;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    new-instance v2, Lc/d/b/a/e/a/ua;

    invoke-direct {v2, v0, v1, v4}, Lc/d/b/a/e/a/ua;-><init>(Lc/d/b/a/e/a/nb;Lc/d/b/a/e/a/mb;Lc/d/b/a/e/a/ha;)V

    .line 2
    iget-object v3, v4, Lc/d/b/a/e/a/pa;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v3}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object v3

    .line 3
    new-instance v5, Lc/d/b/a/e/a/na;

    invoke-direct {v5, v2}, Lc/d/b/a/e/a/na;-><init>(Lc/d/b/a/e/a/ua;)V

    .line 4
    check-cast v3, Lc/d/b/a/e/a/pr;

    .line 5
    iput-object v5, v3, Lc/d/b/a/e/a/pr;->i:Lc/d/b/a/e/a/ts;

    .line 6
    new-instance v2, Lc/d/b/a/e/a/xa;

    invoke-direct {v2, v0, v1, v4}, Lc/d/b/a/e/a/xa;-><init>(Lc/d/b/a/e/a/nb;Lc/d/b/a/e/a/mb;Lc/d/b/a/e/a/ha;)V

    .line 7
    iget-object v3, v4, Lc/d/b/a/e/a/pa;->b:Lc/d/b/a/e/a/ir;

    new-instance v5, Lc/d/b/a/e/a/oa;

    invoke-direct {v5, v4, v2}, Lc/d/b/a/e/a/oa;-><init>(Lc/d/b/a/e/a/pa;Lc/d/b/a/e/a/f8;)V

    const-string v2, "/jsLoaded"

    invoke-interface {v3, v2, v5}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    .line 8
    new-instance v2, Lc/d/b/a/a/v/b/m0;

    invoke-direct {v2}, Lc/d/b/a/a/v/b/m0;-><init>()V

    new-instance v3, Lc/d/b/a/e/a/ya;

    invoke-direct {v3, v0, v4, v2}, Lc/d/b/a/e/a/ya;-><init>(Lc/d/b/a/e/a/nb;Lc/d/b/a/e/a/ha;Lc/d/b/a/a/v/b/m0;)V

    .line 9
    iput-object v3, v2, Lc/d/b/a/a/v/b/m0;->a:Ljava/lang/Object;

    .line 10
    iget-object v2, v4, Lc/d/b/a/e/a/pa;->b:Lc/d/b/a/e/a/ir;

    new-instance v5, Lc/d/b/a/e/a/oa;

    invoke-direct {v5, v4, v3}, Lc/d/b/a/e/a/oa;-><init>(Lc/d/b/a/e/a/pa;Lc/d/b/a/e/a/f8;)V

    const-string v3, "/requestReload"

    invoke-interface {v2, v3, v5}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    .line 11
    iget-object v2, v0, Lc/d/b/a/e/a/nb;->c:Ljava/lang/String;

    const-string v3, ".js"

    invoke-virtual {v2, v3}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v2, v0, Lc/d/b/a/e/a/nb;->c:Ljava/lang/String;

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v5, 0x0

    aput-object v2, v3, v5

    const-string v2, "<!DOCTYPE html><html><head><script src=\"%s\"></script></head><body></body></html>"

    .line 12
    invoke-static {v2, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    new-instance v3, Lc/d/b/a/e/a/ja;

    invoke-direct {v3, v4, v2}, Lc/d/b/a/e/a/ja;-><init>(Lc/d/b/a/e/a/pa;Ljava/lang/String;)V

    invoke-static {v3}, Lc/d/b/a/e/a/pa;->a(Ljava/lang/Runnable;)V

    goto :goto_0

    .line 13
    :cond_0
    iget-object v2, v0, Lc/d/b/a/e/a/nb;->c:Ljava/lang/String;

    const-string v3, "<html>"

    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v2, v0, Lc/d/b/a/e/a/nb;->c:Ljava/lang/String;

    .line 14
    new-instance v3, Lc/d/b/a/e/a/ka;

    invoke-direct {v3, v4, v2}, Lc/d/b/a/e/a/ka;-><init>(Lc/d/b/a/e/a/pa;Ljava/lang/String;)V

    invoke-static {v3}, Lc/d/b/a/e/a/pa;->a(Ljava/lang/Runnable;)V

    goto :goto_0

    .line 15
    :cond_1
    iget-object v2, v0, Lc/d/b/a/e/a/nb;->c:Ljava/lang/String;

    .line 16
    new-instance v3, Lc/d/b/a/e/a/la;

    invoke-direct {v3, v4, v2}, Lc/d/b/a/e/a/la;-><init>(Lc/d/b/a/e/a/pa;Ljava/lang/String;)V

    invoke-static {v3}, Lc/d/b/a/e/a/pa;->a(Ljava/lang/Runnable;)V

    .line 17
    :goto_0
    sget-object v2, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    new-instance v3, Lc/d/b/a/e/a/ab;

    invoke-direct {v3, v0, v1, v4}, Lc/d/b/a/e/a/ab;-><init>(Lc/d/b/a/e/a/nb;Lc/d/b/a/e/a/mb;Lc/d/b/a/e/a/ha;)V

    const-wide/32 v0, 0xea60

    invoke-virtual {v2, v3, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_1

    :catchall_0
    move-exception v0

    const-string v2, "Error creating webview."

    invoke-static {v2, v0}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 18
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v2, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 19
    iget-object v3, v2, Lc/d/b/a/e/a/am;->e:Landroid/content/Context;

    iget-object v2, v2, Lc/d/b/a/e/a/am;->f:Lc/d/b/a/e/a/tm;

    invoke-static {v3, v2}, Lc/d/b/a/e/a/ih;->c(Landroid/content/Context;Lc/d/b/a/e/a/tm;)Lc/d/b/a/e/a/kh;

    move-result-object v2

    const-string v3, "SdkJavascriptFactory.loadJavascriptEngine"

    invoke-interface {v2, v0, v3}, Lc/d/b/a/e/a/kh;->a(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 20
    invoke-virtual {v1}, Lc/d/b/a/e/a/kn;->b()V

    :goto_1
    return-void
.end method
