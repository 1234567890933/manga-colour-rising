.class public final synthetic Lc/d/b/a/e/a/qr;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lc/d/b/a/e/a/ga2;

.field public final c:Lc/d/b/a/e/a/tm;

.field public final d:Lc/d/b/a/a/v/c;

.field public final e:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/ga2;Lc/d/b/a/e/a/tm;Lc/d/b/a/a/v/c;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/qr;->a:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/qr;->b:Lc/d/b/a/e/a/ga2;

    iput-object p3, p0, Lc/d/b/a/e/a/qr;->c:Lc/d/b/a/e/a/tm;

    iput-object p4, p0, Lc/d/b/a/e/a/qr;->d:Lc/d/b/a/a/v/c;

    iput-object p5, p0, Lc/d/b/a/e/a/qr;->e:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 14

    iget-object v0, p0, Lc/d/b/a/e/a/qr;->a:Landroid/content/Context;

    iget-object v5, p0, Lc/d/b/a/e/a/qr;->b:Lc/d/b/a/e/a/ga2;

    iget-object v7, p0, Lc/d/b/a/e/a/qr;->c:Lc/d/b/a/e/a/tm;

    iget-object v10, p0, Lc/d/b/a/e/a/qr;->d:Lc/d/b/a/a/v/c;

    iget-object p1, p0, Lc/d/b/a/e/a/qr;->e:Ljava/lang/String;

    .line 1
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->d:Lc/d/b/a/e/a/ur;

    .line 2
    invoke-static {}, Lc/d/b/a/e/a/ws;->b()Lc/d/b/a/e/a/ws;

    move-result-object v1

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    .line 3
    new-instance v11, Lc/d/b/a/e/a/yn2;

    invoke-direct {v11}, Lc/d/b/a/e/a/yn2;-><init>()V

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-string v2, ""

    .line 4
    invoke-static/range {v0 .. v13}, Lc/d/b/a/e/a/ur;->a(Landroid/content/Context;Lc/d/b/a/e/a/ws;Ljava/lang/String;ZZLc/d/b/a/e/a/ga2;Lc/d/b/a/e/a/r3;Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/j3;Lc/d/b/a/a/v/n;Lc/d/b/a/a/v/c;Lc/d/b/a/e/a/yn2;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)Lc/d/b/a/e/a/ir;

    move-result-object v0

    .line 5
    new-instance v1, Lc/d/b/a/e/a/cn;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/cn;-><init>(Ljava/lang/Object;)V

    .line 6
    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object v2

    new-instance v3, Lc/d/b/a/e/a/sr;

    invoke-direct {v3, v1}, Lc/d/b/a/e/a/sr;-><init>(Lc/d/b/a/e/a/cn;)V

    check-cast v2, Lc/d/b/a/e/a/pr;

    .line 7
    iput-object v3, v2, Lc/d/b/a/e/a/pr;->h:Lc/d/b/a/e/a/ss;

    .line 8
    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ir;->loadUrl(Ljava/lang/String;)V

    return-object v1
.end method
