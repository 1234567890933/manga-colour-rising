.class public final Lc/d/b/a/e/d/c0;
.super Lc/d/b/a/e/d/g$a;
.source ""


# instance fields
.field public final synthetic f:Ljava/lang/Long;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:Landroid/os/Bundle;

.field public final synthetic j:Z

.field public final synthetic k:Z

.field public final synthetic l:Lc/d/b/a/e/d/g;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/d/g;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;ZZ)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/d/c0;->l:Lc/d/b/a/e/d/g;

    iput-object p2, p0, Lc/d/b/a/e/d/c0;->f:Ljava/lang/Long;

    iput-object p3, p0, Lc/d/b/a/e/d/c0;->g:Ljava/lang/String;

    iput-object p4, p0, Lc/d/b/a/e/d/c0;->h:Ljava/lang/String;

    iput-object p5, p0, Lc/d/b/a/e/d/c0;->i:Landroid/os/Bundle;

    iput-boolean p6, p0, Lc/d/b/a/e/d/c0;->j:Z

    iput-boolean p7, p0, Lc/d/b/a/e/d/c0;->k:Z

    const/4 p2, 0x1

    .line 1
    invoke-direct {p0, p1, p2}, Lc/d/b/a/e/d/g$a;-><init>(Lc/d/b/a/e/d/g;Z)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 10

    iget-object v0, p0, Lc/d/b/a/e/d/c0;->f:Ljava/lang/Long;

    if-nez v0, :cond_0

    iget-wide v0, p0, Lc/d/b/a/e/d/g$a;->b:J

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    :goto_0
    move-wide v8, v0

    iget-object v0, p0, Lc/d/b/a/e/d/c0;->l:Lc/d/b/a/e/d/g;

    .line 1
    iget-object v2, v0, Lc/d/b/a/e/d/g;->h:Lc/d/b/a/e/d/gc;

    .line 2
    iget-object v3, p0, Lc/d/b/a/e/d/c0;->g:Ljava/lang/String;

    iget-object v4, p0, Lc/d/b/a/e/d/c0;->h:Ljava/lang/String;

    iget-object v5, p0, Lc/d/b/a/e/d/c0;->i:Landroid/os/Bundle;

    iget-boolean v6, p0, Lc/d/b/a/e/d/c0;->j:Z

    iget-boolean v7, p0, Lc/d/b/a/e/d/c0;->k:Z

    invoke-interface/range {v2 .. v9}, Lc/d/b/a/e/d/gc;->logEvent(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;ZZJ)V

    return-void
.end method
