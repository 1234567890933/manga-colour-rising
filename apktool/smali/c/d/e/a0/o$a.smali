.class public Lc/d/e/a0/o$a;
.super Lc/d/e/x;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/d/e/a0/o;->a(Lc/d/e/i;Lc/d/e/b0/a;)Lc/d/e/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/e/x<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public a:Lc/d/e/x;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/e/x<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:Lc/d/e/i;

.field public final synthetic e:Lc/d/e/b0/a;

.field public final synthetic f:Lc/d/e/a0/o;


# direct methods
.method public constructor <init>(Lc/d/e/a0/o;ZZLc/d/e/i;Lc/d/e/b0/a;)V
    .locals 0

    iput-object p1, p0, Lc/d/e/a0/o$a;->f:Lc/d/e/a0/o;

    iput-boolean p2, p0, Lc/d/e/a0/o$a;->b:Z

    iput-boolean p3, p0, Lc/d/e/a0/o$a;->c:Z

    iput-object p4, p0, Lc/d/e/a0/o$a;->d:Lc/d/e/i;

    iput-object p5, p0, Lc/d/e/a0/o$a;->e:Lc/d/e/b0/a;

    invoke-direct {p0}, Lc/d/e/x;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lc/d/e/c0/a;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/e/c0/a;",
            ")TT;"
        }
    .end annotation

    iget-boolean v0, p0, Lc/d/e/a0/o$a;->b:Z

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lc/d/e/c0/a;->C()V

    const/4 p1, 0x0

    return-object p1

    .line 1
    :cond_0
    iget-object v0, p0, Lc/d/e/a0/o$a;->a:Lc/d/e/x;

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lc/d/e/a0/o$a;->d:Lc/d/e/i;

    iget-object v1, p0, Lc/d/e/a0/o$a;->f:Lc/d/e/a0/o;

    iget-object v2, p0, Lc/d/e/a0/o$a;->e:Lc/d/e/b0/a;

    invoke-virtual {v0, v1, v2}, Lc/d/e/i;->d(Lc/d/e/y;Lc/d/e/b0/a;)Lc/d/e/x;

    move-result-object v0

    iput-object v0, p0, Lc/d/e/a0/o$a;->a:Lc/d/e/x;

    .line 2
    :goto_0
    invoke-virtual {v0, p1}, Lc/d/e/x;->a(Lc/d/e/c0/a;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public b(Lc/d/e/c0/c;Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/e/c0/c;",
            "TT;)V"
        }
    .end annotation

    iget-boolean v0, p0, Lc/d/e/a0/o$a;->c:Z

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lc/d/e/c0/c;->k()Lc/d/e/c0/c;

    return-void

    .line 1
    :cond_0
    iget-object v0, p0, Lc/d/e/a0/o$a;->a:Lc/d/e/x;

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lc/d/e/a0/o$a;->d:Lc/d/e/i;

    iget-object v1, p0, Lc/d/e/a0/o$a;->f:Lc/d/e/a0/o;

    iget-object v2, p0, Lc/d/e/a0/o$a;->e:Lc/d/e/b0/a;

    invoke-virtual {v0, v1, v2}, Lc/d/e/i;->d(Lc/d/e/y;Lc/d/e/b0/a;)Lc/d/e/x;

    move-result-object v0

    iput-object v0, p0, Lc/d/e/a0/o$a;->a:Lc/d/e/x;

    .line 2
    :goto_0
    invoke-virtual {v0, p1, p2}, Lc/d/e/x;->b(Lc/d/e/c0/c;Ljava/lang/Object;)V

    return-void
.end method
