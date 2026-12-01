.class public final Lc/d/b/a/e/a/nx0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/lc0;


# instance fields
.field public final a:Lc/d/b/a/e/a/wf1;

.field public final b:Lc/d/b/a/e/a/ue;

.field public final c:Z

.field public d:Lc/d/b/a/e/a/i50;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/ue;Z)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lc/d/b/a/e/a/nx0;->d:Lc/d/b/a/e/a/i50;

    iput-object p1, p0, Lc/d/b/a/e/a/nx0;->a:Lc/d/b/a/e/a/wf1;

    iput-object p2, p0, Lc/d/b/a/e/a/nx0;->b:Lc/d/b/a/e/a/ue;

    iput-boolean p3, p0, Lc/d/b/a/e/a/nx0;->c:Z

    return-void
.end method


# virtual methods
.method public final a(ZLandroid/content/Context;)V
    .locals 1

    :try_start_0
    iget-boolean p1, p0, Lc/d/b/a/e/a/nx0;->c:Z

    if-eqz p1, :cond_0

    iget-object p1, p0, Lc/d/b/a/e/a/nx0;->b:Lc/d/b/a/e/a/ue;

    .line 1
    new-instance v0, Lc/d/b/a/c/b;

    invoke-direct {v0, p2}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 2
    invoke-interface {p1, v0}, Lc/d/b/a/e/a/ue;->B2(Lc/d/b/a/c/a;)Z

    move-result p1

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/nx0;->b:Lc/d/b/a/e/a/ue;

    .line 3
    new-instance v0, Lc/d/b/a/c/b;

    invoke-direct {v0, p2}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 4
    invoke-interface {p1, v0}, Lc/d/b/a/e/a/ue;->P0(Lc/d/b/a/c/a;)Z

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    if-eqz p1, :cond_3

    iget-object p1, p0, Lc/d/b/a/e/a/nx0;->d:Lc/d/b/a/e/a/i50;

    if-nez p1, :cond_1

    return-void

    :cond_1
    sget-object p1, Lc/d/b/a/e/a/w2;->U0:Lc/d/b/a/e/a/o2;

    .line 5
    sget-object p2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object p2, p2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_2

    iget-object p1, p0, Lc/d/b/a/e/a/nx0;->a:Lc/d/b/a/e/a/wf1;

    iget p1, p1, Lc/d/b/a/e/a/wf1;->S:I

    const/4 p2, 0x2

    if-ne p1, p2, :cond_2

    iget-object p1, p0, Lc/d/b/a/e/a/nx0;->d:Lc/d/b/a/e/a/i50;

    invoke-virtual {p1}, Lc/d/b/a/e/a/i50;->zza()V

    :cond_2
    return-void

    :cond_3
    new-instance p1, Lc/d/b/a/e/a/kc0;

    invoke-direct {p1}, Lc/d/b/a/e/a/kc0;-><init>()V

    throw p1

    :catchall_0
    move-exception p1

    new-instance p2, Lc/d/b/a/e/a/kc0;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/kc0;-><init>(Ljava/lang/Throwable;)V

    throw p2
.end method
