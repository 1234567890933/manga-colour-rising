.class public Lc/d/b/a/e/a/x00;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/hg1;

.field public final b:Lc/d/b/a/e/a/wf1;

.field public final c:Lc/d/b/a/e/a/p50;

.field public final d:Lc/d/b/a/e/a/c60;

.field public final e:Lc/d/b/a/e/a/md1;

.field public final f:Lc/d/b/a/e/a/k40;

.field public final g:Lc/d/b/a/e/a/p70;

.field public final h:Lc/d/b/a/e/a/g60;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/w00;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    iget-object v0, p1, Lc/d/b/a/e/a/w00;->a:Lc/d/b/a/e/a/hg1;

    .line 2
    iput-object v0, p0, Lc/d/b/a/e/a/x00;->a:Lc/d/b/a/e/a/hg1;

    .line 3
    iget-object v0, p1, Lc/d/b/a/e/a/w00;->b:Lc/d/b/a/e/a/wf1;

    .line 4
    iput-object v0, p0, Lc/d/b/a/e/a/x00;->b:Lc/d/b/a/e/a/wf1;

    .line 5
    iget-object v0, p1, Lc/d/b/a/e/a/w00;->c:Lc/d/b/a/e/a/p50;

    .line 6
    iput-object v0, p0, Lc/d/b/a/e/a/x00;->c:Lc/d/b/a/e/a/p50;

    .line 7
    iget-object v0, p1, Lc/d/b/a/e/a/w00;->d:Lc/d/b/a/e/a/c60;

    .line 8
    iput-object v0, p0, Lc/d/b/a/e/a/x00;->d:Lc/d/b/a/e/a/c60;

    .line 9
    iget-object v0, p1, Lc/d/b/a/e/a/w00;->e:Lc/d/b/a/e/a/md1;

    .line 10
    iput-object v0, p0, Lc/d/b/a/e/a/x00;->e:Lc/d/b/a/e/a/md1;

    .line 11
    iget-object v0, p1, Lc/d/b/a/e/a/w00;->f:Lc/d/b/a/e/a/k40;

    .line 12
    iput-object v0, p0, Lc/d/b/a/e/a/x00;->f:Lc/d/b/a/e/a/k40;

    .line 13
    iget-object v0, p1, Lc/d/b/a/e/a/w00;->g:Lc/d/b/a/e/a/p70;

    .line 14
    iput-object v0, p0, Lc/d/b/a/e/a/x00;->g:Lc/d/b/a/e/a/p70;

    .line 15
    iget-object p1, p1, Lc/d/b/a/e/a/w00;->h:Lc/d/b/a/e/a/g60;

    .line 16
    iput-object p1, p0, Lc/d/b/a/e/a/x00;->h:Lc/d/b/a/e/a/g60;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/x00;->d:Lc/d/b/a/e/a/c60;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/b60;->a:Lc/d/b/a/e/a/p80;

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/a/x00;->h:Lc/d/b/a/e/a/g60;

    .line 3
    new-instance v1, Lc/d/b/a/e/a/f60;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/f60;-><init>(Lc/d/b/a/e/a/x00;)V

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    return-void
.end method

.method public b()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/x00;->c:Lc/d/b/a/e/a/p50;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/p50;->O0(Landroid/content/Context;)V

    return-void
.end method
