.class public Lb/i/d/d$a;
.super Lb/i/g/m;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/i/d/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public a:Lb/i/c/b/h$a;


# direct methods
.method public constructor <init>(Lb/i/c/b/h$a;)V
    .locals 0

    invoke-direct {p0}, Lb/i/g/m;-><init>()V

    iput-object p1, p0, Lb/i/d/d$a;->a:Lb/i/c/b/h$a;

    return-void
.end method
