.class public final Lb/a0/y/t/s/a$g;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/a0/y/t/s/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "g"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/lang/Runnable;"
    }
.end annotation


# instance fields
.field public final b:Lb/a0/y/t/s/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/a0/y/t/s/a<",
            "TV;>;"
        }
    .end annotation
.end field

.field public final c:Lc/d/c/a/a/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/c/a/a/a<",
            "+TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lb/a0/y/t/s/a;Lc/d/c/a/a/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb/a0/y/t/s/a<",
            "TV;>;",
            "Lc/d/c/a/a/a<",
            "+TV;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/a0/y/t/s/a$g;->b:Lb/a0/y/t/s/a;

    iput-object p2, p0, Lb/a0/y/t/s/a$g;->c:Lc/d/c/a/a/a;

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Lb/a0/y/t/s/a$g;->b:Lb/a0/y/t/s/a;

    iget-object v0, v0, Lb/a0/y/t/s/a;->b:Ljava/lang/Object;

    if-eq v0, p0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lb/a0/y/t/s/a$g;->c:Lc/d/c/a/a/a;

    invoke-static {v0}, Lb/a0/y/t/s/a;->g(Lc/d/c/a/a/a;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lb/a0/y/t/s/a;->g:Lb/a0/y/t/s/a$b;

    iget-object v2, p0, Lb/a0/y/t/s/a$g;->b:Lb/a0/y/t/s/a;

    invoke-virtual {v1, v2, p0, v0}, Lb/a0/y/t/s/a$b;->b(Lb/a0/y/t/s/a;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lb/a0/y/t/s/a$g;->b:Lb/a0/y/t/s/a;

    invoke-static {v0}, Lb/a0/y/t/s/a;->c(Lb/a0/y/t/s/a;)V

    :cond_1
    return-void
.end method
