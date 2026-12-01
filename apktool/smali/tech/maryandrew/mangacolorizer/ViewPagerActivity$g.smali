.class public Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ltech/maryandrew/mangacolorizer/ViewPagerActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "g"
.end annotation


# instance fields
.field public b:I

.field public final synthetic c:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/ViewPagerActivity;I)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;->c:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p2, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;->b:I

    return-void
.end method


# virtual methods
.method public run()V
    .locals 34

    move-object/from16 v1, p0

    const-string v2, ".jpeg"

    const-string v3, "/"

    const-string v4, "000"

    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;->c:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    new-instance v5, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g$a;

    invoke-direct {v5, v1}, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g$a;-><init>(Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;)V

    invoke-virtual {v0, v5}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    const/16 v5, 0x200

    const/16 v6, 0x500

    invoke-static {v5, v6, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v6

    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v5, v5, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    const/high16 v0, 0x40000

    new-array v0, v0, [I

    const/4 v15, 0x1

    const/4 v14, 0x0

    :try_start_0
    iget-object v7, v1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;->c:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    invoke-virtual {v7}, Landroid/app/Activity;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v7

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "pellets/"

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v9, Ljava/text/DecimalFormat;

    invoke-direct {v9, v4}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    iget v10, v1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;->b:I

    int-to-long v10, v10

    invoke-virtual {v9, v10, v11}, Ljava/text/DecimalFormat;->format(J)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, ".png"

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v7

    invoke-static {v7}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object v7

    invoke-static {v7, v5, v5, v14}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    move-result-object v7
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_3

    const/4 v9, 0x0

    const/16 v10, 0x200

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/16 v13, 0x200

    const/16 v16, 0x200

    move-object v8, v0

    move v5, v14

    move/from16 v14, v16

    :try_start_1
    invoke-virtual/range {v7 .. v14}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    const/4 v9, 0x0

    const/16 v10, 0x200

    const/4 v11, 0x0

    const/16 v12, 0x200

    const/16 v13, 0x200

    const/16 v14, 0x200

    move-object v7, v6

    move-object v8, v0

    invoke-virtual/range {v7 .. v14}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    iget-object v7, v1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;->c:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    invoke-virtual {v7}, Landroid/app/Activity;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v7

    new-instance v8, Ljava/io/File;

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 1
    sget-object v10, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->K:Ljava/io/File;

    .line 2
    invoke-virtual {v10}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v10, Ljava/text/DecimalFormat;

    invoke-direct {v10, v4}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    iget-object v11, v1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;->c:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    iget v11, v11, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->G:I

    add-int/2addr v11, v15

    int-to-long v11, v11

    invoke-virtual {v10, v11, v12}, Ljava/text/DecimalFormat;->format(J)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-direct {v8, v9}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-static {v8}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    move-result-object v8

    invoke-virtual {v7, v8}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object v7

    invoke-static {v7}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object v7

    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v16
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2

    :try_start_2
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v17
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    const/16 v8, 0x200

    :try_start_3
    invoke-static {v7, v8, v8, v5}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    move-result-object v7

    const/4 v9, 0x0

    const/16 v10, 0x200

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/16 v13, 0x200

    const/16 v14, 0x200

    move-object v8, v0

    invoke-virtual/range {v7 .. v14}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    const/4 v9, 0x0

    const/16 v10, 0x200

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/16 v13, 0x200

    const/16 v14, 0x200

    move-object v7, v6

    move-object v8, v0

    invoke-virtual/range {v7 .. v14}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    goto :goto_3

    :catch_0
    move-exception v0

    goto :goto_2

    :catch_1
    move-exception v0

    goto :goto_1

    :catch_2
    move-exception v0

    goto :goto_0

    :catch_3
    move-exception v0

    move v5, v14

    :goto_0
    const/16 v16, 0x200

    :goto_1
    const/16 v17, 0x200

    :goto_2
    invoke-virtual {v0}, Ljava/io/IOException;->printStackTrace()V

    :goto_3
    move/from16 v14, v16

    move/from16 v13, v17

    :try_start_4
    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;->c:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    invoke-virtual {v0}, Landroid/app/Activity;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v0

    const-string v7, "tflite_model_dir/new_josef.png"

    invoke-virtual {v0, v7}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v0

    invoke-static {v0}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    move-result-object v7

    invoke-virtual {v0, v7, v15}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    move-result-object v0

    iget-object v7, v1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;->c:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    .line 3
    iget-object v7, v7, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->D:[I

    const/16 v19, 0x0

    .line 4
    array-length v8, v7

    const/16 v21, 0x0

    const/16 v22, 0x0

    array-length v9, v7

    const/16 v24, 0x1

    move-object/from16 v17, v0

    move-object/from16 v18, v7

    move/from16 v20, v8

    move/from16 v23, v9

    invoke-virtual/range {v17 .. v24}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    const/high16 v7, 0x20000

    new-array v8, v7, [I

    const/16 v19, 0x0

    const/16 v20, 0x200

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x200

    const/16 v24, 0x100

    move-object/from16 v17, v0

    move-object/from16 v18, v8

    invoke-virtual/range {v17 .. v24}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_5

    const/4 v9, 0x0

    const/16 v10, 0x200

    const/4 v11, 0x0

    const/16 v12, 0x400

    const/16 v0, 0x200

    const/16 v16, 0x100

    move-object v7, v6

    move v15, v13

    move v13, v0

    move/from16 v25, v14

    move/from16 v14, v16

    :try_start_5
    invoke-virtual/range {v7 .. v14}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4

    goto :goto_5

    :catch_4
    move-exception v0

    goto :goto_4

    :catch_5
    move-exception v0

    move v15, v13

    move/from16 v25, v14

    :goto_4
    invoke-virtual {v0}, Ljava/io/IOException;->printStackTrace()V

    :goto_5
    :try_start_6
    new-instance v0, Ld/a/a/d;

    iget-object v7, v1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;->c:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    invoke-static {v7}, Ltech/maryandrew/mangacolorizer/Utils;->n(Landroid/content/Context;)Ljava/nio/MappedByteBuffer;

    move-result-object v7

    invoke-virtual {v7}, Ljava/nio/MappedByteBuffer;->asReadOnlyBuffer()Ljava/nio/ByteBuffer;

    move-result-object v7

    invoke-direct {v0, v7}, Ld/a/a/d;-><init>(Ljava/nio/ByteBuffer;)V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_6

    goto :goto_6

    :catch_6
    move-exception v0

    invoke-virtual {v0}, Ljava/io/IOException;->printStackTrace()V

    const/4 v0, 0x0

    :goto_6
    invoke-virtual {v0, v5}, Ld/a/a/f;->c(I)Ld/a/a/h;

    move-result-object v7

    check-cast v7, Lorg/tensorflow/lite/TensorImpl;

    .line 5
    iget-object v7, v7, Lorg/tensorflow/lite/TensorImpl;->b:Ld/a/a/a;

    .line 6
    new-instance v8, Ld/a/a/j/a/c;

    invoke-direct {v8, v7}, Ld/a/a/j/a/c;-><init>(Ld/a/a/a;)V

    invoke-virtual {v8, v6}, Ld/a/a/j/a/c;->b(Landroid/graphics/Bitmap;)V

    invoke-virtual {v0, v5}, Ld/a/a/f;->d(I)Ld/a/a/h;

    move-result-object v7

    check-cast v7, Lorg/tensorflow/lite/TensorImpl;

    .line 7
    iget-object v7, v7, Lorg/tensorflow/lite/TensorImpl;->c:[I

    .line 8
    invoke-virtual {v0, v5}, Ld/a/a/f;->d(I)Ld/a/a/h;

    move-result-object v5

    check-cast v5, Lorg/tensorflow/lite/TensorImpl;

    .line 9
    iget-object v5, v5, Lorg/tensorflow/lite/TensorImpl;->b:Ld/a/a/a;

    .line 10
    invoke-static {v7, v5}, Ld/a/a/j/b/a;->d([ILd/a/a/a;)Ld/a/a/j/b/a;

    move-result-object v5

    invoke-virtual {v8, v6}, Ld/a/a/j/a/c;->b(Landroid/graphics/Bitmap;)V

    invoke-virtual {v8}, Ld/a/a/j/a/c;->a()Ljava/nio/ByteBuffer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    move-result-object v6

    .line 11
    iget-object v7, v5, Ld/a/a/j/b/a;->a:Ljava/nio/ByteBuffer;

    .line 12
    invoke-virtual {v7}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    move-result-object v7

    invoke-virtual {v0, v6, v7}, Ld/a/a/f;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v5}, Ld/a/a/j/b/a;->f()[I

    move-result-object v27

    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    const/16 v5, 0x200

    invoke-static {v5, v5, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v0

    const/16 v28, 0x0

    const/16 v29, 0x200

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x200

    const/16 v33, 0x200

    move-object/from16 v26, v0

    invoke-virtual/range {v26 .. v33}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    move/from16 v5, v25

    const/4 v6, 0x1

    invoke-static {v0, v15, v5, v6}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    move-result-object v0

    :try_start_7
    iget-object v5, v1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;->c:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    iget-boolean v5, v5, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->F:Z

    if-eqz v5, :cond_0

    return-void

    :cond_0
    new-instance v5, Ljava/io/FileOutputStream;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    sget-object v7, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->K:Ljava/io/File;

    .line 14
    invoke-virtual {v7}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v3, Ljava/text/DecimalFormat;

    invoke-direct {v3, v4}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    iget-object v4, v1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;->c:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    iget v4, v4, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->G:I

    const/4 v7, 0x1

    add-int/2addr v4, v7

    int-to-long v7, v4

    invoke-virtual {v3, v7, v8}, Ljava/text/DecimalFormat;->format(J)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v5, v2}, Ljava/io/FileOutputStream;-><init>(Ljava/lang/String;)V

    sget-object v2, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    const/16 v3, 0x64

    invoke-virtual {v0, v2, v3, v5}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z
    :try_end_7
    .catch Ljava/io/FileNotFoundException; {:try_start_7 .. :try_end_7} :catch_7

    goto :goto_7

    :catch_7
    move-exception v0

    invoke-virtual {v0}, Ljava/io/FileNotFoundException;->printStackTrace()V

    :goto_7
    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;->c:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    new-instance v2, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g$b;

    invoke-direct {v2, v1}, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g$b;-><init>(Ltech/maryandrew/mangacolorizer/ViewPagerActivity$g;)V

    invoke-virtual {v0, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method
