.class public abstract Lb/a0/v$a;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/a0/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<B:",
        "Lb/a0/v$a<",
        "**>;W:",
        "Lb/a0/v;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public a:Ljava/util/UUID;

.field public b:Lb/a0/y/s/p;

.field public c:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/work/ListenableWorker;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lb/a0/v$a;->c:Ljava/util/Set;

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v0

    iput-object v0, p0, Lb/a0/v$a;->a:Ljava/util/UUID;

    new-instance v0, Lb/a0/y/s/p;

    iget-object v1, p0, Lb/a0/v$a;->a:Ljava/util/UUID;

    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lb/a0/y/s/p;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    iput-object v0, p0, Lb/a0/v$a;->b:Lb/a0/y/s/p;

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    .line 1
    iget-object v0, p0, Lb/a0/v$a;->c:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    return-void
.end method


# virtual methods
.method public final a()Lb/a0/v;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TW;"
        }
    .end annotation

    move-object v0, p0

    check-cast v0, Lb/a0/o$a;

    .line 1
    new-instance v1, Lb/a0/o;

    invoke-direct {v1, v0}, Lb/a0/o;-><init>(Lb/a0/o$a;)V

    .line 2
    iget-object v0, p0, Lb/a0/v$a;->b:Lb/a0/y/s/p;

    iget-object v0, v0, Lb/a0/y/s/p;->j:Lb/a0/d;

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x18

    if-lt v2, v3, :cond_0

    invoke-virtual {v0}, Lb/a0/d;->a()Z

    move-result v2

    if-nez v2, :cond_2

    .line 3
    :cond_0
    iget-boolean v2, v0, Lb/a0/d;->d:Z

    if-nez v2, :cond_2

    .line 4
    iget-boolean v2, v0, Lb/a0/d;->b:Z

    if-nez v2, :cond_2

    .line 5
    iget-boolean v0, v0, Lb/a0/d;->c:Z

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    goto :goto_1

    :cond_2
    :goto_0
    const/4 v0, 0x1

    .line 6
    :goto_1
    iget-object v2, p0, Lb/a0/v$a;->b:Lb/a0/y/s/p;

    iget-boolean v3, v2, Lb/a0/y/s/p;->q:Z

    if-eqz v3, :cond_5

    if-nez v0, :cond_4

    iget-wide v2, v2, Lb/a0/y/s/p;->g:J

    const-wide/16 v4, 0x0

    cmp-long v0, v2, v4

    if-gtz v0, :cond_3

    goto :goto_2

    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Expedited jobs cannot be delayed"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Expedited jobs only support network and storage constraints"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_5
    :goto_2
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v0

    iput-object v0, p0, Lb/a0/v$a;->a:Ljava/util/UUID;

    new-instance v0, Lb/a0/y/s/p;

    iget-object v2, p0, Lb/a0/v$a;->b:Lb/a0/y/s/p;

    invoke-direct {v0, v2}, Lb/a0/y/s/p;-><init>(Lb/a0/y/s/p;)V

    iput-object v0, p0, Lb/a0/v$a;->b:Lb/a0/y/s/p;

    iget-object v2, p0, Lb/a0/v$a;->a:Ljava/util/UUID;

    invoke-virtual {v2}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lb/a0/y/s/p;->a:Ljava/lang/String;

    return-object v1
.end method
