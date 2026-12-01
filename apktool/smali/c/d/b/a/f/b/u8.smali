.class public final synthetic Lc/d/b/a/f/b/u8;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/f/b/r8;

.field public final c:I

.field public final d:Lc/d/b/a/f/b/s3;

.field public final e:Landroid/content/Intent;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/r8;ILc/d/b/a/f/b/s3;Landroid/content/Intent;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/f/b/u8;->b:Lc/d/b/a/f/b/r8;

    iput p2, p0, Lc/d/b/a/f/b/u8;->c:I

    iput-object p3, p0, Lc/d/b/a/f/b/u8;->d:Lc/d/b/a/f/b/s3;

    iput-object p4, p0, Lc/d/b/a/f/b/u8;->e:Landroid/content/Intent;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/f/b/u8;->b:Lc/d/b/a/f/b/r8;

    iget v1, p0, Lc/d/b/a/f/b/u8;->c:I

    iget-object v2, p0, Lc/d/b/a/f/b/u8;->d:Lc/d/b/a/f/b/s3;

    iget-object v3, p0, Lc/d/b/a/f/b/u8;->e:Landroid/content/Intent;

    .line 1
    iget-object v4, v0, Lc/d/b/a/f/b/r8;->a:Landroid/content/Context;

    check-cast v4, Lc/d/b/a/f/b/v8;

    invoke-interface {v4, v1}, Lc/d/b/a/f/b/v8;->b(I)Z

    move-result v4

    if-eqz v4, :cond_0

    .line 2
    iget-object v2, v2, Lc/d/b/a/f/b/s3;->n:Lc/d/b/a/f/b/u3;

    .line 3
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v4, "Local AppMeasurementService processed last upload request. StartId"

    invoke-virtual {v2, v4, v1}, Lc/d/b/a/f/b/u3;->b(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0}, Lc/d/b/a/f/b/r8;->b()Lc/d/b/a/f/b/s3;

    move-result-object v1

    .line 4
    iget-object v1, v1, Lc/d/b/a/f/b/s3;->n:Lc/d/b/a/f/b/u3;

    const-string v2, "Completed wakeful intent."

    .line 5
    invoke-virtual {v1, v2}, Lc/d/b/a/f/b/u3;->a(Ljava/lang/String;)V

    iget-object v0, v0, Lc/d/b/a/f/b/r8;->a:Landroid/content/Context;

    check-cast v0, Lc/d/b/a/f/b/v8;

    invoke-interface {v0, v3}, Lc/d/b/a/f/b/v8;->a(Landroid/content/Intent;)V

    :cond_0
    return-void
.end method
