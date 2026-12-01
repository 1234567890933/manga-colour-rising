.class public Lb/i/j/a0$d;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/i/j/a0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# instance fields
.field public final a:Lb/i/j/a0;


# direct methods
.method public constructor <init>()V
    .locals 2

    new-instance v0, Lb/i/j/a0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lb/i/j/a0;-><init>(Lb/i/j/a0;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lb/i/j/a0$d;->a:Lb/i/j/a0;

    return-void
.end method

.method public constructor <init>(Lb/i/j/a0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/i/j/a0$d;->a:Lb/i/j/a0;

    return-void
.end method


# virtual methods
.method public a()Lb/i/j/a0;
    .locals 0

    const p0, 0x0

    throw p0
.end method

.method public b(Lb/i/d/b;)V
    .locals 0

    const p0, 0x0

    throw p0
.end method

.method public c(Lb/i/d/b;)V
    .locals 0

    const p0, 0x0

    throw p0
.end method
