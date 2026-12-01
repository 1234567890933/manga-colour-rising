.class public final Lc/d/b/a/e/a/jj0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/t8;


# instance fields
.field public final b:Lc/d/b/a/e/a/y50;

.field public final c:Lc/d/b/a/e/a/wi;

.field public final d:Ljava/lang/String;

.field public final e:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/y50;Lc/d/b/a/e/a/wf1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/jj0;->b:Lc/d/b/a/e/a/y50;

    iget-object p1, p2, Lc/d/b/a/e/a/wf1;->l:Lc/d/b/a/e/a/wi;

    iput-object p1, p0, Lc/d/b/a/e/a/jj0;->c:Lc/d/b/a/e/a/wi;

    iget-object p1, p2, Lc/d/b/a/e/a/wf1;->j:Ljava/lang/String;

    iput-object p1, p0, Lc/d/b/a/e/a/jj0;->d:Ljava/lang/String;

    iget-object p1, p2, Lc/d/b/a/e/a/wf1;->k:Ljava/lang/String;

    iput-object p1, p0, Lc/d/b/a/e/a/jj0;->e:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final b()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/jj0;->b:Lc/d/b/a/e/a/y50;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/x50;->a:Lc/d/b/a/e/a/p80;

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    return-void
.end method

.method public final r0(Lc/d/b/a/e/a/wi;)V
    .locals 4
    .annotation runtime Ljavax/annotation/ParametersAreNonnullByDefault;
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/jj0;->c:Lc/d/b/a/e/a/wi;

    if-eqz v0, :cond_0

    move-object p1, v0

    :cond_0
    if-eqz p1, :cond_1

    iget-object v0, p1, Lc/d/b/a/e/a/wi;->b:Ljava/lang/String;

    iget p1, p1, Lc/d/b/a/e/a/wi;->c:I

    goto :goto_0

    :cond_1
    const/4 p1, 0x1

    const-string v0, ""

    :goto_0
    new-instance v1, Lc/d/b/a/e/a/ki;

    invoke-direct {v1, v0, p1}, Lc/d/b/a/e/a/ki;-><init>(Ljava/lang/String;I)V

    iget-object p1, p0, Lc/d/b/a/e/a/jj0;->b:Lc/d/b/a/e/a/y50;

    iget-object v0, p0, Lc/d/b/a/e/a/jj0;->d:Ljava/lang/String;

    iget-object v2, p0, Lc/d/b/a/e/a/jj0;->e:Ljava/lang/String;

    .line 1
    new-instance v3, Lc/d/b/a/e/a/v50;

    invoke-direct {v3, v1, v0, v2}, Lc/d/b/a/e/a/v50;-><init>(Lc/d/b/a/e/a/mi;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1, v3}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    return-void
.end method

.method public final zza()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/jj0;->b:Lc/d/b/a/e/a/y50;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/u50;->a:Lc/d/b/a/e/a/p80;

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    return-void
.end method
