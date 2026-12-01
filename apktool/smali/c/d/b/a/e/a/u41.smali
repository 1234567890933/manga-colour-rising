.class public final Lc/d/b/a/e/a/u41;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/o81;


# static fields
.field public static final g:Ljava/lang/Object;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:Lc/d/b/a/e/a/i20;

.field public final d:Lc/d/b/a/e/a/gh1;

.field public final e:Lc/d/b/a/e/a/mg1;

.field public final f:Lc/d/b/a/a/v/b/v0;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/u41;->g:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/i20;Lc/d/b/a/e/a/gh1;Lc/d/b/a/e/a/mg1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/u41;->a:Ljava/lang/String;

    iput-object p2, p0, Lc/d/b/a/e/a/u41;->b:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/e/a/u41;->c:Lc/d/b/a/e/a/i20;

    iput-object p4, p0, Lc/d/b/a/e/a/u41;->d:Lc/d/b/a/e/a/gh1;

    iput-object p5, p0, Lc/d/b/a/e/a/u41;->e:Lc/d/b/a/e/a/mg1;

    .line 1
    sget-object p1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p1, p1, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 2
    invoke-virtual {p1}, Lc/d/b/a/e/a/am;->e()Lc/d/b/a/a/v/b/v0;

    move-result-object p1

    iput-object p1, p0, Lc/d/b/a/e/a/u41;->f:Lc/d/b/a/a/v/b/v0;

    return-void
.end method


# virtual methods
.method public final zza()Lc/d/b/a/e/a/ct1;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ct1;"
        }
    .end annotation

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    sget-object v1, Lc/d/b/a/e/a/w2;->h3:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lc/d/b/a/e/a/u41;->c:Lc/d/b/a/e/a/i20;

    iget-object v2, p0, Lc/d/b/a/e/a/u41;->e:Lc/d/b/a/e/a/mg1;

    iget-object v2, v2, Lc/d/b/a/e/a/mg1;->d:Lc/d/b/a/e/a/ds2;

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/i20;->a(Lc/d/b/a/e/a/ds2;)V

    iget-object v1, p0, Lc/d/b/a/e/a/u41;->d:Lc/d/b/a/e/a/gh1;

    invoke-virtual {v1}, Lc/d/b/a/e/a/gh1;->a()Landroid/os/Bundle;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    :cond_0
    new-instance v1, Lc/d/b/a/e/a/t41;

    invoke-direct {v1, p0, v0}, Lc/d/b/a/e/a/t41;-><init>(Lc/d/b/a/e/a/u41;Landroid/os/Bundle;)V

    invoke-static {v1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0
.end method
