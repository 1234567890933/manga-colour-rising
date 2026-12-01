.class public final Lc/d/b/a/e/a/j30;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/j70;


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:Lc/d/b/a/e/a/mg1;

.field public final d:Lc/d/b/a/e/a/tm;

.field public final e:Lc/d/b/a/a/v/b/v0;

.field public final f:Lc/d/b/a/e/a/uo0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/mg1;Lc/d/b/a/e/a/tm;Lc/d/b/a/a/v/b/v0;Lc/d/b/a/e/a/uo0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/j30;->b:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/j30;->c:Lc/d/b/a/e/a/mg1;

    iput-object p3, p0, Lc/d/b/a/e/a/j30;->d:Lc/d/b/a/e/a/tm;

    iput-object p4, p0, Lc/d/b/a/e/a/j30;->e:Lc/d/b/a/a/v/b/v0;

    iput-object p5, p0, Lc/d/b/a/e/a/j30;->f:Lc/d/b/a/e/a/uo0;

    return-void
.end method


# virtual methods
.method public final R(Lc/d/b/a/e/a/hg1;)V
    .locals 0

    return-void
.end method

.method public final z0(Lc/d/b/a/e/a/xh;)V
    .locals 8

    sget-object p1, Lc/d/b/a/e/a/w2;->U1:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v0, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Lc/d/b/a/e/a/j30;->e:Lc/d/b/a/a/v/b/v0;

    invoke-interface {p1}, Lc/d/b/a/a/v/b/v0;->p()Lc/d/b/a/e/a/wl;

    move-result-object v4

    .line 3
    sget-object p1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, p1, Lc/d/b/a/a/v/u;->k:Lc/d/b/a/a/v/g;

    .line 4
    iget-object v1, p0, Lc/d/b/a/e/a/j30;->b:Landroid/content/Context;

    iget-object v2, p0, Lc/d/b/a/e/a/j30;->d:Lc/d/b/a/e/a/tm;

    iget-object p1, p0, Lc/d/b/a/e/a/j30;->c:Lc/d/b/a/e/a/mg1;

    iget-object v6, p1, Lc/d/b/a/e/a/mg1;->f:Ljava/lang/String;

    if-eqz v4, :cond_0

    .line 5
    iget-object p1, v4, Lc/d/b/a/e/a/wl;->d:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    move-object v5, p1

    const/4 v3, 0x0

    const/4 v7, 0x0

    .line 6
    invoke-virtual/range {v0 .. v7}, Lc/d/b/a/a/v/g;->a(Landroid/content/Context;Lc/d/b/a/e/a/tm;ZLc/d/b/a/e/a/wl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 7
    :cond_1
    iget-object p1, p0, Lc/d/b/a/e/a/j30;->f:Lc/d/b/a/e/a/uo0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/uo0;->a()V

    return-void
.end method
